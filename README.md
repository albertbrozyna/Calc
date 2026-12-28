# Calculator

An Android calculator with a simple and an advanced mode, written in Kotlin with XML layouts. I made it during my studies, in March 2025.

<p>
  <img src="docs/menu.png" alt="Start menu" width="220">
  <img src="docs/simple.png" alt="Simple calculator" width="220">
  <img src="docs/advanced.png" alt="Advanced calculator" width="220">
</p>

## Features

- **Simple mode:** addition, subtraction, multiplication, division, sign change, backspace and clear.
- **Advanced mode:** adds `sin`, `cos`, `tan`, `ln`, `log`, `sqrt`, `x^2` and `x^y`. Angles are in radians.
- **Input checks:** repeated operators and second decimal points are ignored or replaced. Division by zero shows a message.
- **Rotation:** the current expression stays on the screen when the phone is rotated.
- **Long expressions:** the display scrolls horizontally.

Expressions are calculated from left to right as you type, without operator precedence: `2 + 3 * 4` gives `20`. Results are cut to four decimal places.

## Known issues

- `ln` and `log` of a single number return its square root: `log(100)` gives `10`. They work after an expression, for example `50+50` followed by `log` gives `2`.
- Very large results lose zeros from the exponent: `100000 * 100000` shows `1.0E1`.
- Both screens contain their own copy of the calculation code, and there are no unit tests beyond the Android Studio template.

## Code

| File | Contents |
|---|---|
| [`SimpleCalc.kt`](app/src/main/java/com/example/test/SimpleCalc.kt) | simple mode |
| [`AdvancedCalc.kt`](app/src/main/java/com/example/test/AdvancedCalc.kt) | advanced mode |
| [`MainActivity.kt`](app/src/main/java/com/example/test/MainActivity.kt), [`About.kt`](app/src/main/java/com/example/test/About.kt) | start menu and app information |
| [`res/layout`](app/src/main/res/layout) | screen layouts |

## Running it

You need Android Studio, or JDK 17 or newer with Android SDK 35. The app runs on Android 8.0 (API 26) and newer.

Open the project in Android Studio and run the `app` configuration, or build the APK from the command line:

```bash
git clone https://github.com/albertbrozyna/Calc.git
cd Calc
sh gradlew assembleDebug
```

The APK is saved in `app/build/outputs/apk/debug/`.
