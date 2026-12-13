# [Vortex Needle Field](https://kodejava.org/how-do-i-animate-a-vortex-vector-field-in-java-swing/)

**[SwingLoops — Episode 013](https://youtube.com/shorts/RH911cTFeRw)**

525 stationary arrows turn as two opposite vortices orbit the center. Direction controls hue, while field strength controls arrow length.

## Run

Requires a JDK 25 and a desktop environment supporting Swing. From this directory:

```sh
javac VortexNeedleField.java
java VortexNeedleField
```

![Vortex Needle Field](preview.png)

No external dependencies are required. Close the window to exit.

## How it works

At each grid point, the program sums two softened tangential vector fields and a small horizontal background flow. The arrows remain at fixed positions: this shows instantaneous directions, not particle trajectories or a full fluid simulation.

The two vortex centers orbit in a repeating 12-second cycle. A Swing timer requests repainting.

## Customize

Change STEP for grid density, 300 for core softening, .002 for background flow, or CYCLE for speed.

[Source code](VortexNeedleField.java) · [Shorts package](shorts.md) · [Kode Java](https://kodejava.org/)
