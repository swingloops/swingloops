# [Starfield Warp](https://kodejava.org/how-do-i-create-a-starfield-animation-in-java-swing/)

**[SwingLoops — Episode 009](https://www.youtube.com/shorts/Tdj9pZTxdbk)**

Fly through 420 stars rendered with Java Swing and Java 2D. Perspective projection turns fixed star coordinates and changing depth into outward motion and growing light trails.

## Requirements

- A JDK 25 with `java` and `javac` available in your terminal.
- A desktop environment that supports Swing.

## Run the animation

From the repository root:

```sh
cd examples/009-starfield-warp
javac StarfieldWarp.java
java StarfieldWarp
```

![Starfield Warp](preview.png)

Close the window to exit. The preferred drawing area is 450 × 800 pixels.

## How it works

Each star moves from a depth of 4.0 toward 0.2. Its screen coordinates are calculated as:

```text
screenX = focal × x / z
screenY = focal × y / z
```

Smaller depth values move stars outward on the screen. A second projection at a slightly greater depth creates each trail's tail.

Stars fade in and out around their depth resets. Random offsets distribute them throughout the journey, and a fixed seed keeps the arrangement reproducible. The animation repeats every 12 seconds.

A Swing timer requests repaints; elapsed time determines the current positions.

## Customize it

- Change `COUNT` to adjust star density.
- Reduce `CYCLE` for faster motion.
- Increase the tail offset from `0.045` for longer streaks.
- Adjust `FOCAL` to change the projection scale.

[Source code](StarfieldWarp.java) · [Kode Java tutorials](https://kodejava.org/)