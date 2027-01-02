package com.pocketnt.app;

import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * TinyDroid (the tinydroidmicrog fork) inside this Windows, with microG and Aurora
 * Store. The TinyDroid program and its Windows image are about a hundred megabytes,
 * so they are deliberately not bundled into the APK: the user puts the folder in
 * Windows once (C:\Tinydroid, or Desktop/Downloads) and this menu finds and runs it
 * with the --pocketnt preset. Nothing Google and no microG/Aurora APK is bundled
 * either; the guide points at their official sources. All file searching and log
 * reading happens on a background thread.
 */
final class TinyDroid {
    private TinyDroid() { }

    static void show(MainActivity a) {
        String[] rows = {
            a.getString(R.string.tinydroid_run),
            a.getString(R.string.tinydroid_guide),
            a.getString(R.string.tinydroid_gamelog),
        };
        new AlertDialog.Builder(a).setTitle(R.string.bar_tinydroid)
                .setItems(rows, (d, i) -> {
                    if (i == 0) run(a);
                    else if (i == 1) guide(a);
                    else gamelog(a);
                })
                .setNegativeButton(R.string.close, null).show();
    }

    /** Where tinydroid.exe may live, as Windows paths below the root (C:\). */
    private static List<File> exeCandidates(File root) {
        List<File> out = new ArrayList<>();
        String[] places = {
            "Tinydroid/tinydroid.exe", "tinydroid.exe",
            "Program Files/Tinydroid/tinydroid.exe",
            "Users/user/Desktop/Tinydroid/tinydroid.exe",
            "Users/user/Downloads/Tinydroid/tinydroid.exe",
            "Users/user/Documents/Tinydroid/tinydroid.exe",
            "Users/user/Desktop/tinydroid.exe",
            "Users/user/Downloads/tinydroid.exe",
        };
        for (String p : places) out.add(new File(root, p));
        // One level down in Desktop/Downloads, whatever the folder was named.
        for (String dir : new String[] {"Users/user/Desktop", "Users/user/Downloads"}) {
            File[] kids = new File(root, dir).listFiles();
            if (kids == null) continue;
            for (File kid : kids) if (kid.isDirectory()) out.add(new File(kid, "tinydroid.exe"));
        }
        return out;
    }

    private static File findExe(File root) {
        for (File f : exeCandidates(root)) if (f.isFile()) return f;
        return null;
    }

    private static String windowsPath(File root, File f) {
        String rel = root.toURI().relativize(f.toURI()).getPath();
        return "C:\\" + rel.replace('/', '\\');
    }

    private static void run(MainActivity a) {
        File root = a.session.kernel.root();
        new Thread(() -> {
            File exe = findExe(root);
            a.runOnUiThread(() -> {
                if (a.isDestroyed()) return;
                if (exe == null) {
                    new AlertDialog.Builder(a).setTitle(R.string.bar_tinydroid)
                            .setMessage(R.string.tinydroid_missing)
                            .setPositiveButton(R.string.tinydroid_guide, (d, w) -> guide(a))
                            .setNegativeButton(R.string.close, null).show();
                    return;
                }
                String path = windowsPath(root, exe);
                String cmd = (path.contains(" ") ? "\"" + path + "\"" : path) + " --pocketnt";
                if (!a.session.running()) a.launch(null);  // Windows first; the line queues behind its shell
                new Thread(() -> {
                    for (int i = 0; i < 120 && a.session.link() == null; i++) {
                        try { Thread.sleep(250); } catch (InterruptedException e) { return; }
                    }
                    Link link = a.session.link();
                    if (link != null) link.start(cmd);
                    a.runOnUiThread(() -> {
                        if (!a.isDestroyed())
                            Toast.makeText(a, a.getString(link != null ? R.string.tinydroid_started : R.string.tinydroid_not_started),
                                    Toast.LENGTH_LONG).show();
                    });
                }, "pocketnt-tinydroid").start();
            });
        }, "pocketnt-tinydroid-find").start();
    }

    private static void guide(MainActivity a) {
        new AlertDialog.Builder(a).setTitle(R.string.tinydroid_guide)
                .setMessage(R.string.tinydroid_guide_text)
                .setPositiveButton(R.string.tinydroid_microg_site, (d, w) -> open(a, "https://microg.org"))
                .setNeutralButton(R.string.tinydroid_aurora_site,
                        (d, w) -> open(a, "https://f-droid.org/packages/com.aurora.store/"))
                .setNegativeButton(R.string.close, null).show();
    }

    private static void open(MainActivity a, String url) {
        try {
            a.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        } catch (android.content.ActivityNotFoundException e) {
            Toast.makeText(a, url, Toast.LENGTH_LONG).show();
        }
    }

    /** Copies the newest tinydroid.log's gamelog lines (or its tail) so they can be shared. */
    private static void gamelog(MainActivity a) {
        File root = a.session.kernel.root();
        new Thread(() -> {
            File log = findLog(root);
            String text = null;
            if (log != null) {
                try {
                    text = tail(log, 65536);
                    StringBuilder game = new StringBuilder();
                    for (String line : text.split("\n")) if (line.contains("gamelog:")) game.append(line).append('\n');
                    if (game.length() > 0) text = game.toString();
                } catch (IOException ignored) {
                    text = null;
                }
            }
            String said = text;
            a.runOnUiThread(() -> {
                if (a.isDestroyed()) return;
                if (said == null || said.isEmpty()) {
                    Toast.makeText(a, R.string.tinydroid_no_log, Toast.LENGTH_LONG).show();
                    return;
                }
                ClipboardManager cm = a.getSystemService(ClipboardManager.class);
                cm.setPrimaryClip(ClipData.newPlainText("tinydroid gamelog", said));
                Intent share = new Intent(Intent.ACTION_SEND).setType("text/plain")
                        .putExtra(Intent.EXTRA_SUBJECT, "tinydroid gamelog")
                        .putExtra(Intent.EXTRA_TEXT, said);
                a.startActivity(Intent.createChooser(share, a.getString(R.string.tinydroid_gamelog)));
                Toast.makeText(a, R.string.tinydroid_log_copied, Toast.LENGTH_SHORT).show();
            });
        }, "pocketnt-tinydroid-log").start();
    }

    private static File findLog(File root) {
        File best = null;
        List<File> dirs = new ArrayList<>();
        File exe = findExe(root);
        if (exe != null) dirs.add(exe.getParentFile());
        for (String p : new String[] {"Tinydroid", "Users/user/Desktop/Tinydroid",
                "Users/user/Downloads/Tinydroid", "Users/user", ""})
            dirs.add(new File(root, p));
        for (File dir : dirs) {
            File f = new File(dir, "tinydroid.log");
            if (f.isFile() && (best == null || f.lastModified() > best.lastModified())) best = f;
            File storage = new File(dir, "storage/tinydroid.log");
            if (storage.isFile() && (best == null || storage.lastModified() > best.lastModified())) best = storage;
        }
        return best;
    }

    private static String tail(File f, int max) throws IOException {
        try (RandomAccessFile in = new RandomAccessFile(f, "r")) {
            long from = Math.max(0, in.length() - max);
            byte[] b = new byte[(int) (in.length() - from)];
            in.seek(from);
            in.readFully(b);
            return new String(b, StandardCharsets.UTF_8);
        }
    }
}
