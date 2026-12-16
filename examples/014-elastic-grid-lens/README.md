# [Elastic Grid Lens](https://kodejava.org/how-do-i-create-an-elastic-grid-distortion-in-java-swing/)

**[SwingLoops — Episode 014](https://youtube.com/shorts/UZKXmcWTB34)**

A moving point pushes a glowing cyan-and-purple grid outward. The lines curve around the point and return to their original positions as it moves away.

## Run

Requires a JDK 25 and a desktop environment supporting Swing. From this directory:

```sh
javac ElasticGridLens.java
java ElasticGridLens
```

![Elastic Grid Lens](preview.png)

No external libraries or image assets are required. Close the window to exit.

## How it works

Each original grid point is displaced radially using a Gaussian falloff. Sampled points form curved polylines. The lens follows a figure-eight-like path that repeats every 12 seconds.

This is a prescribed coordinate deformation, not a spring, cloth, or optical simulation.

## Customize

- RADIUS controls the width of the influence.
- PUSH controls the outward displacement.
- STEP controls spacing between grid lines.
- CYCLE controls animation duration.

[Java source](ElasticGridLens.java) · [Kode Java](https://kodejava.org/)
