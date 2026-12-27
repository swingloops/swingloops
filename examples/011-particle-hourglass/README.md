# [Particle Hourglass](https://kodejava.org/how-do-i-animate-a-particle-hourglass-in-java-swing/)

**[SwingLoops — Episode 011](https://youtube.com/shorts/OsRYMJRmkyg)**

Golden particles travel through a narrow neck and fill the lower chamber of a glowing hourglass. This is a scripted particle animation, not a granular physics simulation.

## Run

Requires a JDK 25 and a desktop environment supporting Swing:

```sh
cd examples/011-particle-hourglass
javac ParticleHourglass.java
java ParticleHourglass
```

![Particle Hourglass](preview.png)

## How it works

A fixed random seed distributes 650 particles in a triangular chamber. Each particle receives a different launch time. It first moves toward the neck, then moves to a mirrored destination in the lower chamber. Smoothstep easing controls both stages.

The 12-second sequence fades out before resetting. A Swing timer requests repaints while elapsed time determines each particle's progress.

## Customize

- Change `COUNT` for particle density.
- Change `7.5` for the spread of launch times.
- Change `1.15` for each particle's travel duration.
- Keep the final arrival before the fade begins at 11 seconds.
- Change preferred window dimensions without changing logical canvas constants.

[Source code](ParticleHourglass.java) · [Kode Java tutorials](https://kodejava.org/)
