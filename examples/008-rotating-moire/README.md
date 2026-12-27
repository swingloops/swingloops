# [Rotating Moiré](https://kodejava.org/how-do-i-create-an-animated-moire-pattern-in-java-swing/)

**[SwingLoops — Episode 008](https://youtube.com/shorts/xNJpQjhrPPU)**

Two layers of parallel lines create broad moving bands as one layer rotates. The bands emerge from the overlap; they are not drawn separately.

## Requirements

- A JDK 25 with `java` and `javac` available in your terminal.
- A desktop environment that supports Swing.

## Run the animation

From the repository root:

```sh
cd examples/008-rotating-moire
javac RotatingMoire.java
java RotatingMoire
```

![Rotating Moiré](preview.png)

Close the window to exit.

## Controls

| Key | View                   |
|-----|------------------------|
| `1` | Fixed lines only.      |
| `2` | Two stationary layers. |
| `3` | Animated rotation.     |

The animation opens in mode 3.

## How it works

Java 2D draws one fixed grid and a second grid rotated between 3 and 17 degrees. Their repeating overlaps form a larger moiré pattern.

A sine function varies the angle over a 12-second cycle. A Swing timer requests repaints, while elapsed time determines the rotation.

The preferred drawing area is 450 × 800 pixels. Resizing preserves the logical canvas proportions.

## Customize it

- Change `SPACING` to adjust the distance between lines.
- Change the stroke width to alter coverage and contrast.
- Adjust the average angle and angular variation.
- Increase `CYCLE` for slower motion.

[Source code](RotatingMoire.java) · [Kode Java tutorials](https://kodejava.org/)