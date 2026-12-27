# [Rainbow Sort](https://kodejava.org/how-do-i-animate-insertion-sort-with-rainbow-bars-in-java-swing/)

**[SwingLoops — Episode 015](https://youtube.com/shorts/KACPsqv_KtU)**

Forty-eight shuffled rainbow bars slide into height order using insertion sort. Color and height identify each bar while adjacent swaps change its position.

## Run

Requires Java 25, plus a desktop environment supporting Swing. No external dependencies are required. Close the window to exit.

```sh
javac RainbowSort.java
java RainbowSort
```

![Rainbow Sort](preview.png)

## How it works

The constructor runs insertion sort once and records a cloned array after every adjacent swap. Painting replays those states over ten seconds. Each value keeps its height and color; interpolation moves it between positions.

The 14-second cycle includes an initial hold, ten seconds of sorting, a sorted hold, and a fade before reset. The swap counter tracks completed recorded swaps, not comparisons or elapsed execution time.

## Customize

Change the random seed for a new arrangement, COUNT for bar count, or the ten-second playback duration. Adjust the cycle and fade timing together if changing the overall timeline.

[Source](RainbowSort.java) · [Kode Java](https://kodejava.org/)
