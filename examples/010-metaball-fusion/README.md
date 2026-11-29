# [Metaball Fusion](https://kodejava.org/how-do-i-animate-merging-metaballs-in-java-swing/)

**[SwingLoops — Episode 010](https://youtube.com/shorts/_vb8OlZ8eLM)**

Five moving fields form luminous blobs that merge and separate as their centers approach and move apart. This is a scalar-field effect, not a fluid simulation.

## Run

```sh
cd examples/010-metaball-fusion
javac MetaballFusion.java
java MetaballFusion
```

![Metalball Fusion](preview.png)

No external libraries or image assets are required. Close the window to exit.

## How it works

Each pixel receives the sum of five inverse-square-like fields. Values near one form the glowing boundary, while values above one fill the blob. When two fields overlap, their sum creates a connecting neck without drawing that neck as a separate shape.

Sine and cosine move the centers through a repeating 12-second trajectory. A Swing timer requests repaints every 33 milliseconds. The 180 × 320 image scales proportionally into the window.

## Customize

- Increase `196.0` to enlarge the blobs.
- Change the orbit amplitudes `48` and `70` to alter separation.
- Increase `CYCLE` to slow the motion.
- Adjust the threshold interval `0.94–1.06` to soften the boundary.

Compilation verified with JDK 25; visual playback has not yet been verified.

[Source code](MetaballFusion.java) · [Kode Java](https://kodejava.org/)
