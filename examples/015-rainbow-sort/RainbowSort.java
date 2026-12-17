import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import javax.swing.*;

public class RainbowSort extends JPanel {
    private static final int W = 450, H = 800, COUNT = 48;
    private static final double CYCLE = 14.0;
    private final List<int[]> states = new ArrayList<>();
    private final Timer timer = new Timer(16, _ -> repaint());
    private long start;

    public RainbowSort() {
        setPreferredSize(new Dimension(W, H));
        setBackground(new Color(7, 13, 25));
        List<Integer> values = new ArrayList<>();
        for (int i = 0; i < COUNT; i++) values.add(i);
        Collections.shuffle(values, new Random(42));
        int[] order = new int[COUNT];
        for (int i = 0; i < COUNT; i++) order[i] = values.get(i);
        states.add(order.clone());

        // Insertion sort, recording every adjacent swap.
        for (int i = 1; i < COUNT; i++) {
            for (int j = i; j > 0 && order[j - 1] > order[j]; j--) {
                int temp = order[j];
                order[j] = order[j - 1];
                order[j - 1] = temp;
                states.add(order.clone());
            }
        }
    }

    @Override public void addNotify() {
        super.addNotify();
        start = System.nanoTime();
        timer.start();
    }

    @Override public void removeNotify() {
        timer.stop();
        super.removeNotify();
    }

    @Override protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics.create();
        try {
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            double scale = Math.min(getWidth() / (double) W,
                                    getHeight() / (double) H);
            g.translate((getWidth() - W * scale) / 2,
                        (getHeight() - H * scale) / 2);
            g.scale(scale, scale);
            double seconds = (System.nanoTime() - start) / 1e9;
            double t = seconds % CYCLE;
            double progress = Math.clamp((t - 1) / 10, 0.0, 1.0);
            double frame = progress * (states.size() - 1);
            int first = (int) frame;
            int second = Math.min(first + 1, states.size() - 1);
            double blend = frame - first;
            blend = blend * blend * (3 - 2 * blend);

            int[] a = states.get(first), b = states.get(second);
            int[] from = new int[COUNT], to = new int[COUNT];
            for (int i = 0; i < COUNT; i++) {
                from[a[i]] = i;
                to[b[i]] = i;
            }

            float alpha = (float) Math.min(
                    Math.clamp(t / .25, 0.0, 1.0),
                    Math.clamp(14 - t, 0.0, 1.0));
            g.setComposite(AlphaComposite.SrcOver.derive(alpha));
            double cell = 390.0 / COUNT;
            for (int value = 0; value < COUNT; value++) {
                double position = from[value] +
                        (to[value] - from[value]) * blend;
                double height = 35 + value * 390.0 / (COUNT - 1);
                double x = 30 + position * cell;
                g.setColor(Color.getHSBColor(
                        value / (float) COUNT * .82f, .72f, 1f));
                g.fill(new RoundRectangle2D.Double(
                        x, 625 - height, cell - 1.5, height, 3, 3));
            }
            g.setColor(new Color(219, 235, 248));
            g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 19));
            String label = progress >= 1 ? "ORDER FOUND" : "INSERTION SORT";
            g.drawString(label, (W - g.getFontMetrics().stringWidth(label)) / 2, 170);
            g.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
            String count = first + " / " + (states.size() - 1) + " swaps";
            g.drawString(count, (W - g.getFontMetrics().stringWidth(count)) / 2, 670);
        } finally {
            g.dispose();
        }
    }

    static void main() {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("SwingLoops - Rainbow Sort");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new RainbowSort());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
