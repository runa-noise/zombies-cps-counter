![ZCC Logo](src/main/resources/logo.png)
# Zombies CPS Counter
Download: [Latest version](https://github.com/runa-noise/zombies-cps-counter/releases/latest), [All versions](https://github.com/runa-noise/zombies-cps-counter/releases)

A client-side mod for Hypixel Zombies. It provides CPS-related data that can serve as supporting evidence of legitimate play.

However, this mod alone **cannot** fully prove that a player is legit.

This mod can also be used in other games or on other servers.

## Features
- Disable each feature individually in the config.
- To change the position of the HUD, use /zcc command.

### Click Timeline
- It displays a click timeline, allowing you to see the intervals between individual
  clicks and the duration for which each button was held down over the last second.

### Mouse Indicator
- It shows the current state of the mouse buttons, indicating whether they are pressed or released.
- Very short clicks may not be visible.

### Dual CPS Counter
- It provides two types of CPS counters.
- "All CPS" counts the clicks that Minecraft detects.
- "Direct CPS" counts the clicks detected by a Windows mouse hook, excluding any clicks with an injected flag.
  However, this **does not** prove that the clicks came from the player's own physical input.
- "Direct CPS" is only available on Windows.
- Since the two CPS values ​​are detected at different points in time, a discrepancy can occur even without the use of cheats.

### Click Stats
- It shows statistics for clicks over the last second.
- "Interval" is the time between two consecutive button presses.
- "Hold" is how long the button was held down for each click.
- Each is shown as the mean ± standard deviation, along with the CV and the number of samples (n).
- CV (Coefficient of Variation) is the standard deviation divided by the mean. A lower value means more consistent timing.
- Statistics are shown only when there are at least 5 samples.
- CV is shown as "-" when the mean is 0.

## License
This project is licensed under the MIT License as specified in the [LICENSE](LICENSE) file.<br>
It allows for personal use, modification, distribution, and commercial use under the license
and copyright notice, and it comes with no warranty or liability.

## Changelog

### 1.1.2
12-10-2026
- Fix a bug.
  - anchor is not loaded from config.

### 1.1.1
12-10-2026
- Fix bugs.
  - anchor is not saved.
  - default pos is not saved as negative value.

### 1.1.0
12-09-2026
- Change HUD editor.

### 1.0.0
12-05-2026
- First release.
