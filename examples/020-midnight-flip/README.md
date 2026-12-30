# Midnight Flip

**[SwingLoops 020](https://youtube.com/shorts/r9OQ2Md1GjQ)**

Six mechanical digits turn together as December 31, 2026 becomes January 1, 2027. The simulated clock starts ten seconds before midnight on every run, independent of the system date.

![Midnight Flip](preview.png)

## Run

Save the source as `MidnightFlip.java`. Open a terminal in its folder with JDK 25 or later installed and run

```shell
javac MidnightFlip.java
java MidnightFlip
```

The 450 × 800 window repeats a 12-second simulation. Close it to exit. No external libraries or assets are needed.

## Explore the flip

- Read the rows from top to bottom as hours, minutes and seconds.
- Each digit uses two clipped halves. A cosine controls the height of the moving flap.
- At midnight the digits turn gold and 72 pieces of confetti spread outward.
- To slow each flip, replace `(t - tick - .6) / .4` with `(t - tick - .2) / .8`. The clock still advances once per second.

[Source](MidnightFlip.java) · [Kode Java tutorial](https://kodejava.org)
