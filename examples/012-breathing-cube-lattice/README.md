# [Breathing Cube Lattice](https://kodejava.org/how-do-i-animate-a-rotating-cube-lattice-in-java-swing/)

**[SwingLoops — Episode 012](https://youtube.com/shorts/WHLPd9h3qeg)**

Twenty-seven glowing wireframe cubes rotate as a 3 × 3 × 3 lattice. Their centers move apart and together while cube sizes remain fixed.

## Requirements and run instructions

Requires Java 25 and a desktop environment supporting Swing. From the repository root:

```sh
cd examples/012-breathing-cube-lattice
javac BreathingCubeLattice.java
java BreathingCubeLattice
```

![Breathing Cube Lattice](preview.png)

## How it works

Each cube has eight vertices and twelve edges. The program rotates its vertices around the Y and X axes, then uses their transformed x and y coordinates as an orthographic projection. Depth controls opacity rather than perspective size.

Sine varies the spacing between cube centers from 38 to 76 logical pixels. All motion repeats every 12 seconds.

This transparent wireframe effect does not perform hidden-line removal. Rear edges remain visible.

## Customize

- Change `halfSize` to alter cube size.
- Change `57 + 19 * Math.sin(phase)` to alter separation.
- Increase `CYCLE` for slower motion.
- Adjust the two-stroke widths for a different glow.

[Source code](BreathingCubeLattice.java) · [Kode Java](https://kodejava.org/)
