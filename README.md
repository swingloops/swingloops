# SwingLoops

Creative Java Swing animations from the SwingLoops YouTube Shorts series. Explore colorful visual effects, learn the math behind the motion, and run the examples yourself.

Each episode pairs a short animation with runnable Java source code and a tutorial on [Kode Java](https://kodejava.org/category/swing-loops/).

## What you'll find

- Self-contained animation examples using Java Swing and Java 2D.
- Source code you can compile and run without external libraries.
- Instructions and customization ideas for each animation.
- Tutorials explaining the drawing techniques and mathematics.

## Requirements

- A Java Development Kit (JDK) with `java` and `javac` available in your terminal.
- A desktop environment that supports Swing windows.

Check each example's README for its tested JDK version. The first example was compiled with JDK 25.

## Episodes

| Episode | Animation                                                           | What you'll learn                                                                                                                       |
|---------|---------------------------------------------------------------------|-----------------------------------------------------------------------------------------------------------------------------------------|
| 001     | [Neon Hexagon Vortex](examples/001-neon-hexagonal-vortex/README.md) | Drawing polygons with trigonometry, rotating shapes, cycling colors, and layering transparent strokes for a neon glow.                  |
| 002     | [Pendulum Wave](examples/002-pendulum-wave/README.md)               | Creating synchronized cycles with different oscillation frequencies, positioning pendulums with trigonometry, and drawing glowing bobs. |
| 003     | [Spirograph Bloom](examples/003-spirograph-bloom/README.md)         | Drawing hypotrochoid curves, calculating closed patterns, and revealing rainbow strokes with a neon glow.                               |
| 004     | [Particle Text Morph](examples/004-particle-text-morph/README.md)   | Sampling text pixels, easing particles between shapes, and drawing a soft glow.                                                         |
| 005     | [Ripple Interference](examples/005-ripple-interference/README.md)   | Combining circular waves, caching spatial calculations, and coloring a pixel buffer.                                                    |
| 006 | [Domino Spiral](examples/006-domino-spiral/README.md) | Spacing tiles along a spiral, staggering their start times, and easing each fall. |
| 007 | [Fractal Tree Bloom](examples/007-fractal-tree-bloom/README.md) | Growing a recursive tree, easing branch growth, and adding a gentle sway. |
| 008 | [Rotating Moiré](examples/008-rotating-moire/README.md) | Creating emergent bands from overlapping line grids and animating Java 2D rotations. |
| 009 | [Starfield Warp](examples/009-starfield-warp/README.md) | Projecting depth onto a 2D canvas, drawing light trails, and fading recycled stars. |
| 010 | [Metaball Fusion](examples/010-metaball-fusion/README.md) | Summing scalar fields to create merging blobs and glowing threshold boundaries. |
| 011 | [Particle Hourglass](examples/011-particle-hourglass/README.md) | Sampling triangular regions, staggering particle journeys, and clipping particles to a chamber. |
| 012 | [Breathing Cube Lattice](examples/012-breathing-cube-lattice/README.md) | Rotating 3D vertices, projecting wireframe cubes, and animating lattice spacing. |
| 013 | [Vortex Needle Field](examples/013-vortex-needle-field/README.md) | Adding vector fields, orienting arrows with atan2, and mapping direction to color. |
| 014 | [Elastic Grid Lens](examples/014-elastic-grid-lens/README.md) | Warping grid coordinates with Gaussian falloff and sampling curved lines. |
| 015 | [Rainbow Sort](examples/015-rainbow-sort/README.md) | Recording insertion-sort swaps and animating persistent bar identities between array states. |
| 016 | [Bezier Light Painter](examples/016-bezier-light-painter/README.md) | Constructing quadratic Bezier curves with nested linear interpolation and animated guide points. |
| 017 | [XOR Diamond](examples/017-xor-diamond/README.md) | Growing a Rule 90 fractal with boolean XOR and reflecting generations across a shared center row. |
| 018 | [Christmas Light Tree](examples/018-christmas-light-tree/README.md) | Wrapping lights around a cone, simulating depth and looping snowfall for a Christmas special. |
| 019 | [Solar Eclipse](examples/019-solar-eclipse/README.md) | Cutting a crescent with Area.subtract(), easing the Moon through totality and animating a solar corona. |
| 020 | [Midnight Flip](examples/020-midnight-flip/README.md) | Animating a New Year flip clock using clipped digits, cosine scaling and midnight rollover. |

Tutorial and video links will be added as episodes are published.

## Repository layout

Examples follow this layout:

```text
examples/
└── 001-neon-hexagon-vortex/
    ├── README.md
    ├── NeonVortex.java
    └── preview.png
```

Each episode lives in its own directory. Its README contains run instructions, a preview, and notes about the animation.

## Run an example

Download or clone this repository, then open a terminal in its root directory. For the first episode, run:

```sh
cd examples/001-neon-hexagon-vortex
javac NeonVortex.java
java NeonVortex
```

Close the animation window to exit. Maven and Gradle are not required for the standalone examples.

## Experiment with the code

Try changing one parameter at a time, then compile and run the example again. Depending on the animation, you can explore:

- Shape counts, sizes, and spacing.
- Rotation speed and cycle duration.
- Color palettes, stroke widths, and opacity.
- Window dimensions and background colors.

The examples use Swing timers to request repaints and create their interfaces on the event-dispatch thread. Drawing takes place in `paintComponent()`.

## Learn more

Visit [kodejava.org](https://kodejava.org/category/swing-loops/) for Java tutorials and explanations of the techniques used in SwingLoops.
