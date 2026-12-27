# Solar Eclipse

**[SwingLoops — Episode 019](https://youtube.com/shorts/T5rcQgbtPHU)** 

Watch a crescent shrink to a sliver, then disappear as a golden corona lights up. This stylized 12-second loop uses Java 2D shape subtraction and a reversible moon path.

![Solar Eclipse](preview.png)

## Run

Save the file as `SolarEclipse.java`. With JDK 25 or later installed, open a terminal in the same directory and run

```shell
javac SolarEclipse.java
java SolarEclipse
```

The 450 × 800 window scales with its contents. Close it to stop the animation. No external libraries or image files are required.

## Try it

- Watch for totality at 3 and 9 seconds.
- Replace `380 * c * c * c` with `380 * c` to see how much faster the moon crosses the center.
- Change 1800 in the glow calculation to 7200 to make the rays appear earlier.

[Java source](SolarEclipse.java) · [Kode Java tutorial](https://kodejava.org)
