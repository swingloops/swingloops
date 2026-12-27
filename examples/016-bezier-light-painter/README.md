# [Bézier Light Painter](https://kodejava.org/how-do-i-animate-a-bezier-curve-with-de-casteljaus-algorithm-in-java-swing/)

**[SwingLoops — Episode 016](https://youtube.com/shorts/KACPsqv_KtU)**

Two points slide along the sides of a triangle. A third point slides between them, tracing a glowing quadratic Bézier curve. The golden construction line makes the geometry visible.

## Run

Requires a JDK 25 and a desktop environment supporting Swing:

```sh
javac BezierLightPainter.java
java BezierLightPainter
```

![Bézier Light Painter](preview.png)

## How it works

Linear interpolation is applied three times: once on each side of the control polygon, then between the two intermediate points. This is de Casteljau's construction for a quadratic Bézier curve.

A cosine-controlled parameter moves from zero to one and back over 12 seconds. The visible colored curve grows and retracts with that parameter. This is parameter-space motion, not constant-speed motion along the curve.

## Customize

Change the coordinates a, b, and c to reshape the curve. Increase SAMPLES for more detailed line-segment rendering. Change CYCLE to adjust duration.

[Source code](BezierLightPainter.java) · [Kode Java](https://kodejava.org/)
