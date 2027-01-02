# Changelog

## 0.6.4 (vibe)

- Ported official PocketNT 0.6.2/0.6.3 engine on top of the vibe custom UI, FPS overlay and GPU memory fallback.
- TinyDroid + microG + Aurora menu: run TinyDroid with the `--pocketnt` preset and game log, microG/Aurora guide, copy/share gamelog.
- Fixed ANR: kernel start, callbacks and log trimming moved off the main thread.

- Replaced upstream PocketNT website and automation with ExpressiveDesk project files.
- Updated the application name and repository links.
- Added a Material You tonal theme, rounded controls, a new splash animation, and a new launcher icon.
- Added a persistent FPS overlay for the whole Windows desktop.
## 0.6.3

A repair of what 0.6.2 broke.

- **VS Code, Claude, Antigravity and other programs made with Electron** closed by themselves some seconds after their start ([#1333](https://github.com/everettjf/PocketNT/issues/1333), [#1335](https://github.com/everettjf/PocketNT/issues/1335)).
- **Windows in Spanish** had the taskbar, Start and the menus the wrong way round, as for Arabic ([#1337](https://github.com/everettjf/PocketNT/issues/1337), [#1349](https://github.com/everettjf/PocketNT/issues/1349)).
- **No taskbar and no desktop icons** on phones whose Linux does not let one program look into another ([#1284](https://github.com/everettjf/PocketNT/issues/1284)).
- **Games on phones with 8 GB of memory or less** see as much graphics memory as with 0.6.1, in case that is why some became slower. We could not repeat it on our phones, so please tell us whether it helps ([#1353](https://github.com/everettjf/PocketNT/issues/1353), [#1332](https://github.com/everettjf/PocketNT/issues/1332)).
- **Everything starts faster again after large programs were installed or removed**, such as Microsoft 365: what Windows remembers of its settings is made smaller at the next start after 2 MB of changes, not 16. On a Pixel 10 Pro with Office, the desktop came after 1 second instead of 12, and File Explorer after 6 instead of 58.
- **Check marks in menus** keep their shape where menus are laid out from the right. By MosheL, [#1291](https://github.com/everettjf/PocketNT/pull/1291).
- **The volume mixer** finds the speakers. By sinyuryuu, [#1313](https://github.com/everettjf/PocketNT/pull/1313).
- **Mac**: pictures of more than 3 million pixels can be pasted into Windows programs. By sinyuryuu, [#1294](https://github.com/everettjf/PocketNT/pull/1294).

## 0.6.2

**Programs that closed by themselves, or did not start**

- **Chrome** no longer ends with an access violation in `advapi32.dll` some time after its start ([#1199](https://github.com/everettjf/PocketNT/issues/1199)).
- **Huawei phones**: 32-bit programs start, and Edge and Chrome no longer close after some seconds. We have no such phone: this was tested by making a Pixel behave like one ([#1182](https://github.com/everettjf/PocketNT/issues/1182), [#1177](https://github.com/everettjf/PocketNT/issues/1177), [#1195](https://github.com/everettjf/PocketNT/issues/1195), [#991](https://github.com/everettjf/PocketNT/issues/991)).
- **Music programs** and others that use Windows' media controls get them; the call failed before ([#1187](https://github.com/everettjf/PocketNT/issues/1187), [#1123](https://github.com/everettjf/PocketNT/issues/1123)).
- **Open with** works in every program, and lists the apps of Android, too. *Default programs* in the Settings app's place says what opens web pages, pictures, music and other files ([#1168](https://github.com/everettjf/PocketNT/issues/1168), [#1191](https://github.com/everettjf/PocketNT/issues/1191), [#1192](https://github.com/everettjf/PocketNT/issues/1192), [#482](https://github.com/everettjf/PocketNT/issues/482)).
- **32-bit programs whose files are changed in memory while they run**, such as WeCom with documents. By gggame2, [#1099](https://github.com/everettjf/PocketNT/pull/1099).
- **Programs drawn with wgpu** start: Direct3D 12 says how fast its timestamps count. By ptrinh, [#1239](https://github.com/everettjf/PocketNT/pull/1239).
- **A VPN that connects while Windows runs** has a name server, as the phone's other networks do; on mobile data, programs found no addresses ([#1267](https://github.com/everettjf/PocketNT/issues/1267)).
- **Calls between programs that are canceled** leave no threads behind, and the next ones are made; Citrix Workspace collected a hundred such threads. By sinyuryuu, [#1232](https://github.com/everettjf/PocketNT/pull/1232).

**Video, graphics and sound**

- **Video is decoded by the phone's hardware** in programs that use Windows' own decoders, x86, x64 and ARM64: H.264 video, and AAC sound. By 2590648904, [#1100](https://github.com/everettjf/PocketNT/pull/1100) ([#1208](https://github.com/everettjf/PocketNT/issues/1208)).
- **Games see up to 4 GB of graphics memory** on phones that have it. By Suxto, [#1164](https://github.com/everettjf/PocketNT/pull/1164).
- **Live wallpapers** show their picture behind the desktop's icons. By bread390831-dot, [#1225](https://github.com/everettjf/PocketNT/pull/1225).
- **PrintWindow**, with which programs share or copy a window, gives its picture. By sinyuryuu, [#1241](https://github.com/everettjf/PocketNT/pull/1241).
- **Sound** answers unknown flags and empty buffers as Windows does. By sinyuryuu, [#1146](https://github.com/everettjf/PocketNT/pull/1146).

**Mouse, keyboard and touch**

- **The mouse in games**: a captured mouse and trackpad turn the view, also on an external display, and the pointer's speed can be set. Games that read the keyboard with DirectInput get its keys. By SukaEc, [#1210](https://github.com/everettjf/PocketNT/pull/1210).
- **The edges of a window** show the arrows that say they can be dragged, and so do the lines between the columns of a list. By sinyuryuu, [#1265](https://github.com/everettjf/PocketNT/pull/1265), [#1231](https://github.com/everettjf/PocketNT/pull/1231) ([#1217](https://github.com/everettjf/PocketNT/issues/1217)).
- **The right mouse button** of some mice was taken for *Back* ([#1160](https://github.com/everettjf/PocketNT/issues/1160)), and the floating mouse button jumped when a second finger touched the screen ([#1163](https://github.com/everettjf/PocketNT/issues/1163)).
- **One finger draws**: a new setting for drawing programs, with which two fingers scroll ([#1107](https://github.com/everettjf/PocketNT/issues/1107)).
- **Popups, pointer messages and idle programs** behave as on Windows in more cases. By JamieJiami, [#1242](https://github.com/everettjf/PocketNT/pull/1242).
- **A language that is installed with the keys of another** types with those keys. By ptrinh, [#1240](https://github.com/everettjf/PocketNT/pull/1240).

**The desktop**

- **The battery** is shown beside the clock ([#968](https://github.com/everettjf/PocketNT/issues/968)).
- **Start** shows a program that was just installed the first time it is opened, too. By ptrinh, [#1262](https://github.com/everettjf/PocketNT/pull/1262).
- **Hebrew, Persian, Urdu and other languages** that are written from the right have the taskbar, Start and the menus that way. By MosheL, [#1243](https://github.com/everettjf/PocketNT/pull/1243).
- **Tray menus of programs written in Go** no longer grow. By ptrinh, [#1261](https://github.com/everettjf/PocketNT/pull/1261).

**For developers**

- **Debuggers** can start a program or attach to one, stop at breakpoints, and see its threads and modules. Other threads still run while one is stopped. By unreliablecode, [#1212](https://github.com/everettjf/PocketNT/pull/1212).
- **Job objects** tell a program the limits it runs under, **mandatory labels** are kept, and there is a **page file** also where the Linux below has no swap. By ptrinh, [#1238](https://github.com/everettjf/PocketNT/pull/1238), and sinyuryuu, [#1228](https://github.com/everettjf/PocketNT/pull/1228), [#1227](https://github.com/everettjf/PocketNT/pull/1227).
- **Calls that newer Windows apps make** are answered. By vthonte, [#1252](https://github.com/everettjf/PocketNT/pull/1252), [#1253](https://github.com/everettjf/PocketNT/pull/1253), [#1254](https://github.com/everettjf/PocketNT/pull/1254).

**Setup**

- **An .iso file** is taken where an .esd is expected, if it has the same build of Windows. By gaochenhao131208, [#1167](https://github.com/everettjf/PocketNT/pull/1167).
- **Drivers of programs** are added also right after Windows has started. By sinyuryuu, [#1194](https://github.com/everettjf/PocketNT/pull/1194).

**Linux and Mac (Beta)**

- **The button with the three lines** in the taskbar opens its menu ([#1042](https://github.com/everettjf/PocketNT/issues/1042)).
- **Linux**: the log says which GPU is used, or why none is, and a driver that needs the older way gets it ([#1223](https://github.com/everettjf/PocketNT/issues/1223)).
- **Mac**: a program that draws starts without a wait of ten seconds after a macOS update, and no longer stays without the GPU. By sinyuryuu, [#1214](https://github.com/everettjf/PocketNT/pull/1214), [#1260](https://github.com/everettjf/PocketNT/pull/1260).

## 0.6.1

- **Programs with two or more windows that draw on the GPU**, such as Roblox Studio, no longer use up the phone's memory. Since 0.5.7, each of their frames had new pictures made for the display, and the old ones were not given back: about 2 GB in 5 seconds on a Pixel. Android then ended PocketNT, and all of Windows with it ([#1159](https://github.com/everettjf/PocketNT/issues/1159)).
- **x64 and 32-bit programs that fail at every start** get well by themselves when the cause is a damaged file among those that Windows keeps of their translation, as can be left when Android ends the app. Such a file was used again each time; now it is thrown away after the first failure, and the program is translated anew. Seen with Steam.
- **On a Mac**, PocketNT may have as many files open as it needs. Started from the Finder it could have 256, and large programs such as Steam stopped the whole machine ([#1174](https://github.com/everettjf/PocketNT/issues/1174)).

## 0.6.0

**Graphics**

- **Blender 4.5 LTS for ARM64** opens with OpenGL and shows its scene, in the solid view on a Pixel 10 Pro and a Pixel 6, and in the material preview on the Pixel 10 Pro ([#713](https://github.com/everettjf/PocketNT/issues/713), [#695](https://github.com/everettjf/PocketNT/issues/695)). On the Pixel 6 the material preview stops the GPU and Blender ends: one of its shaders works in groups of 1024 threads, and that GPU takes 512.
- **OpenGL 4.3**: compute shaders, storage buffers, images that shaders write to, and buffers that stay mapped. Tessellation is not there yet.
- **Vulkan** for programs of all three architectures, x86, x64 and ARM64. It was written anew, for all of Vulkan 1.3 ([#132](https://github.com/everettjf/PocketNT/issues/132), [#717](https://github.com/everettjf/PocketNT/issues/717)).
- **Games in full screen have the whole screen.** One that asks for a smaller screen, as most older games do, was pushed aside by the margin for the phone's round corners, and the taskbar lay over its bottom ([#614](https://github.com/everettjf/PocketNT/issues/614), [#1082](https://github.com/everettjf/PocketNT/issues/1082)).
- **Text in games that draw with 16 bits**: Windows' own text was refused on such a picture, so a game showed everything but its words ([#521](https://github.com/everettjf/PocketNT/issues/521)).
- **Games that ask for the statistics of their frames** no longer end with a division by zero in `dxgi.dll` ([#1017](https://github.com/everettjf/PocketNT/issues/1017), [#449](https://github.com/everettjf/PocketNT/issues/449)).
- **Minecraft and other programs with an older GLFW** may ask about every pixel format; the answer to one of Windows' own ended them with "Failed to retrieve pixel format attributes" ([#1024](https://github.com/everettjf/PocketNT/issues/1024)).
- **The taskbar is drawn at once** when the display scale changes or the screen turns, by VdanielVPL ([#1134](https://github.com/everettjf/PocketNT/pull/1134)).

**Programs**

- **File Explorer's menus are where they belong**: *File*, *New*, *Properties* and the other drop-down menus of its ribbon opened in the corner of the screen, or were not seen at all ([#1120](https://github.com/everettjf/PocketNT/issues/1120)).
- **Dev-C++ shows what a program prints.** So does every console program that a 32-bit program starts in a console of its own ([#396](https://github.com/everettjf/PocketNT/issues/396)).
- **Programs made with Node.js take a file for the same one.** Its volume had one number when it was asked for by the file's name and another by a handle; AI tools said that a file *changed while it was being read* ([#1133](https://github.com/everettjf/PocketNT/issues/1133)).
- **Programs that wait for a pipe of messages** find it ([#1081](https://github.com/everettjf/PocketNT/issues/1081)).
- **The Startup folder works**: what is in it starts with Windows, and so do screen readers such as NVDA that are set to start after signing in ([#1049](https://github.com/everettjf/PocketNT/issues/1049)).
- **Programs start faster where large ones are installed**, such as Visual Studio or Office: changes to the registry are tidied up sooner, which every program reads when it starts.
- **x64 games on newer phones** no longer end with `c000008e` when they take the logarithm of 0, as some did while loading a world or a room (#1144, #1165).
- **DISM** has its files. This is for a Windows that is installed from now on; what is there already is not changed ([#1143](https://github.com/everettjf/PocketNT/issues/1143)).
- **Programs see who they are**: one that is installed as a package learns its name and its place from Windows, and others are told clearly that they are none. By Tushar-AI-Dev, [#1060](https://github.com/everettjf/PocketNT/pull/1060), [#1061](https://github.com/everettjf/PocketNT/pull/1061), [#1062](https://github.com/everettjf/PocketNT/pull/1062).
- **Large pictures take less memory** where nothing is drawn on them, and Start closes when the display scale changes. By VdanielVPL, [#1096](https://github.com/everettjf/PocketNT/pull/1096), [#1097](https://github.com/everettjf/PocketNT/pull/1097).
- **Programs hear that Windows' first setup is over**, and a desktop's name that does not fit is told as they expect. By sinyuryuu, [#1118](https://github.com/everettjf/PocketNT/pull/1118), [#1128](https://github.com/everettjf/PocketNT/pull/1128).
- **32-bit programs** see the processor's memory nodes as Windows tells them. By mf9593, [#1103](https://github.com/everettjf/PocketNT/pull/1103).

**Keyboard, sound and looks**

- **Chinese and Japanese with a keyboard that has keys**: Backspace, Esc and the arrows are for what the input method composes, also if it shows that in a window of its own, and a tap of Shift switches it. *Keyboard with keys for Windows only* in the menu keeps Android's input method out; Ctrl+Alt+Space brings the keyboard on the screen ([#678](https://github.com/everettjf/PocketNT/issues/678), [#1058](https://github.com/everettjf/PocketNT/issues/1058), [#1114](https://github.com/everettjf/PocketNT/issues/1114), [#1131](https://github.com/everettjf/PocketNT/issues/1131)).
- **The bars of Android stay away** after the app comes back to the front ([#678](https://github.com/everettjf/PocketNT/issues/678)).
- **Sound** has more in reserve when it begins, and keeps what it has learned about the phone, so it stutters less ([#841](https://github.com/everettjf/PocketNT/issues/841)); memory that a program never wrote is not played. By sinyuryuu, [#1116](https://github.com/everettjf/PocketNT/pull/1116).
- **Dark programs with buttons of their own in the menu bar**, such as MetaTrader 5, should have all of it dark now ([#1045](https://github.com/everettjf/PocketNT/issues/1045)).
- **Dark colors like Windows'**: the app's own keyboard, touchpad and pages are neutral dark gray, no longer dark blue.

**When something goes wrong**

- **One program no longer takes the whole desktop with it** when Task Manager or Windows' error report looks at a program that is just ending. All of Windows closed then ([#1152](https://github.com/everettjf/PocketNT/issues/1152)).
- **The report says why a program ended**: which one, what happened, in which library and where it was called from, how much memory it and the phone had, and what the last exception was if another program ended it, as browsers do. It is kept over the next starts of Windows, so a report may also be made later.
- **The report says when Android ended PocketNT**, in words: most often because memory was short. The log notes how memory goes down and which programs have it.
- **Web addresses are typed once** with keyboards that take up a word again after a dot, such as Samsung's: *discord.com* became *discord.discord.com*. We have no such keyboard here to try it with.

**Linux and Mac**

- **32-bit programs run on older x64 processors, too**, those without `fsgsbase` (before about 2012) on Linux. By hjfisher, [#1098](https://github.com/everettjf/PocketNT/pull/1098).
- **Full screen** is also in the menu of PocketNT's icon in the system's tray, not only Ctrl+Alt+Enter ([#1138](https://github.com/everettjf/PocketNT/issues/1138)).
- **Vulkan** on Linux for programs of all three architectures.
- **x64 programs** keep instructions that only look like a read of the clock. By sinyuryuu, [#1115](https://github.com/everettjf/PocketNT/pull/1115).
- The kernel can be built without Android's NDK. By er2off, [#1127](https://github.com/everettjf/PocketNT/pull/1127).

## PocketNT 0.5.7

- Improved Direct3D 8/9, GPU presentation, compressed textures, and gamepad support.
- Improved Blender, Sublime Text, OpenSSH, fonts, transparency, and audio latency.

## PocketNT 0.5.6

- Added the on-screen virtual Xbox gamepad and XInput improvements.
- Improved sound, microphone, setup, dark-mode rendering, and program compatibility.

## PocketNT 0.5.5

- Fixed Huawei startup, desktop icons, 32-bit program loading, OLE DB/ADO, .NET classes, and disc images.

## PocketNT 0.5.3

- Added screen sharing, speech, stack-end exceptions, and initial on-screen gamepad support.
