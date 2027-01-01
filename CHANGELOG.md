# Changelog

## Unreleased

- Replaced upstream PocketNT website and automation with ExpressiveDesk project files.
- Updated the application name and repository links.
- Added a Material You tonal theme, rounded controls, a new splash animation, and a new launcher icon.
- Added a persistent FPS overlay for the whole Windows desktop.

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
