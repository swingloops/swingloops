# [XOR Diamond](https://kodejava.org/how-do-i-animate-a-rule-90-fractal-in-java-swing/)

**[SwingLoops — Episode 017](https://youtube.com/shorts/hf8chPxmSUo)**

One lit cell grows into a Sierpiński triangle. A reflected copy grows upward until the two share a bright central row.

## Run

With JDK 25 or later, open a terminal in the directory containing `XorDiamond.java` and run

```shell
javac XorDiamond.java
java XorDiamond
```

![XOR Diamond](preview.png)

The 450 × 800 Swing window loops every 12 seconds. Close it to exit. No external libraries are required.

## How it works

- Rule 90 lights a cell when exactly one diagonal parent is lit.
- A boolean array stores 64 generations. The two outer columns stay dark.
- Java 2D mirrors each row around the horizontal center. The newest three rows shine white.
- The pattern grows for five seconds, holds for two and retracts for five.

Try changing `^` to `|` and watch what happens to the triangular holes.

[Java source](XorDiamond.java) · [Kode Java tutorial](https://kodejava.org)
