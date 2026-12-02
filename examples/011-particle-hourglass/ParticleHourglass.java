import java.awt.*;
import java.awt.geom.*;
import java.util.Random;
import javax.swing.*;

public class ParticleHourglass extends JPanel {
    private static final int W = 450, H = 800, COUNT = 650;
    private static final double CYCLE = 12;
    private final double[] x = new double[COUNT], y = new double[COUNT];
    private final Timer timer = new Timer(16, _ -> repaint());
    private long start;

    public ParticleHourglass() {
        setPreferredSize(new Dimension(W, H));
        setBackground(new Color(8, 15, 27));
        Random random = new Random(42);
        for (int i = 0; i < COUNT; i++) {
            // Uniform sampling in the upper triangular chamber.
            double depth = Math.sqrt(random.nextDouble());
            x[i] = (random.nextDouble() * 2 - 1) * 130 * depth;
            y[i] = -210 * depth;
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

    private static double clamp(double u) {
        return Math.max(0, Math.min(1, u));
    }

    private static double ease(double u) {
        return u * u * (3 - 2 * u);
    }

    @Override protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics.create();
        try {
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            double scale = Math.min(getWidth() / (double) W,
                                    getHeight() / (double) H);
            g.translate(getWidth() / 2.0, getHeight() / 2.0);
            g.scale(scale, scale);

            double t = ((System.nanoTime() - start) / 1e9) % CYCLE;
            // Fade before resetting the particle positions.
            float alpha = (float) Math.min(clamp(t / .3), clamp(12 - t));
            g.setComposite(AlphaComposite.SrcOver.derive(alpha));

            Path2D chamber = new Path2D.Double();
            chamber.moveTo(-140, -220);
            chamber.lineTo(140, -220);
            chamber.lineTo(0, 0);
            chamber.closePath();
            chamber.moveTo(0, 0);
            chamber.lineTo(140, 220);
            chamber.lineTo(-140, 220);
            chamber.closePath();

            Graphics2D sand = (Graphics2D) g.create();
            try {
                sand.clip(chamber);
                for (int i = 0; i < COUNT; i++) {
                    double launch = .6 + 7.5 * i / (COUNT - 1.0);
                    double u = clamp((t - launch) / 1.15);
                    double px, py;
                    if (u < .5) {
                        double blend = ease(u * 2);
                        px = x[i] * (1 - blend);
                        py = y[i] * (1 - blend);
                    } else {
                        double blend = ease((u - .5) * 2);
                        px = -x[i] * blend;
                        py = -y[i] * blend;
                    }
                    sand.setColor(new Color(248,
                            171 + i % 60, 66 + i % 45));
                    sand.fill(new Ellipse2D.Double(px - 1.3, py - 1.3, 2.6, 2.6));
                }
            } finally {
                sand.dispose();
            }

            g.setColor(new Color(118, 206, 225, 180));
            g.setStroke(new BasicStroke(2f));
            g.draw(chamber);
            g.setColor(new Color(203, 225, 237));
            g.fillRoundRect(-157, -233, 314, 12, 8, 8);
            g.fillRoundRect(-157, 221, 314, 12, 8, 8);
        } finally {
            g.dispose();
        }
    }

    static void main() {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("SwingLoops - Particle Hourglass");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new ParticleHourglass());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
