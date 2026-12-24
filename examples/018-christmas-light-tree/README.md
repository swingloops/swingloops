# [Christmas Light Tree](https://kodejava.org/how-do-i-animate-a-christmas-tree-made-of-lights-in-java-swing/)

**[SwingLoops — Episode 018](https://youtube.com/shorts/iGqfmrG1s2w)**

A single spiral of 1,440 lights turns under a gold star. Snow falls behind it, and a pulse travels down the branches. The scene repeats every 12 seconds.

## Run the animation

Save the source as `ChristmasLightTree.java`. Open a terminal in its directory with JDK 25 or later installed.

```shell
javac ChristmasLightTree.java
java ChristmasLightTree
```

![Christmas Light Tree](preview.png)

The window opens at 450 × 800. Resize it to scale the drawing. Close it to exit.

Swing and Java 2D handle the entire animation. No images or external libraries are needed.

## Experiment

Change 11 to 6 in the angle calculation for broader gaps between turns. Replace `Math.sqrt(i / 1440.0)` with `i / 1440.0` to see the lights bunch up near the star.

[Java source](ChristmasLightTree.java) · [Kode Java tutorial](https://kodejava.org)