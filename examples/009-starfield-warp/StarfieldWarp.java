import java.awt.*;
import java.awt.geom.*;
import java.util.Random;
import javax.swing.*;

public class StarfieldWarp extends JPanel {
    private static final int WIDTH = 450;
    private static final int HEIGHT = 800;
    private static final int COUNT = 420;
    private static final double CYCLE = 12.0;
    private static final double FOCAL = 260.0;

    private final double[] x = new double[COUNT];
    private final double[] y = new double[COUNT];
    private final double[] offset = new double[COUNT];
    private final Timer timer = new Timer(16, _ -> repaint());
    private long startedAt;

    public StarfieldWarp() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(new Color(5, 9, 20));

        Random random = new Random(42);
        for (int i = 0; i < COUNT; i++) {
            double angle = random.nextDouble() * 2 * Math.PI;
            double radius = 0.12 + 1.8 * Math.sqrt(random.nextDouble());
            x[i] = radius * Math.cos(angle);
            y[i] = radius * Math.sin(angle);
            offset[i] = random.nextDouble();
        }
    }

    @Override
    public void addNotify() {
        super.addNotify();
        startedAt = System.nanoTime();
        timer.start();
    }

    @Override
    public void removeNotify() {
        timer.stop();
        super.removeNotify();
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics.create();

        try {
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            double scale = Math.min(
                    getWidth() / (double) WIDTH,
                    getHeight() / (double) HEIGHT);
            g.translate(getWidth() / 2.0, getHeight() / 2.0);
            g.scale(scale, scale);
            g.clipRect(-WIDTH / 2, -HEIGHT / 2, WIDTH, HEIGHT);

            double seconds = (System.nanoTime() - startedAt) / 1e9;
            double phase = (seconds % CYCLE) / CYCLE;

            for (int i = 0; i < COUNT; i++) {
                double progress = (phase + offset[i]) % 1.0;
                double z = 4.0 - 3.8 * progress;

                double screenX = FOCAL * x[i] / z;
                double screenY = FOCAL * y[i] / z;

                double previousZ = Math.min(4.0, z + 0.045);
                double tailX = FOCAL * x[i] / previousZ;
                double tailY = FOCAL * y[i] / previousZ;

                // Hide each star as it enters or leaves its depth cycle.
                double fadeIn = Math.min(1, progress / 0.08);
                double fadeOut = Math.min(1, (1 - progress) / 0.06);
                float alpha = (float) (fadeIn * fadeOut);
                float width = (float) (0.6 + 1.8 * progress);

                g.setColor(new Color(110, 192, 255));
                g.setComposite(
                        AlphaComposite.SrcOver.derive(alpha * 0.13f));
                g.setStroke(new BasicStroke(width + 4f,
                        BasicStroke.CAP_ROUND,
                        BasicStroke.JOIN_ROUND));
                g.draw(new Line2D.Double(
                        tailX, tailY, screenX, screenY));

                g.setColor(new Color(225, 244, 255));
                g.setComposite(AlphaComposite.SrcOver.derive(alpha));
                g.setStroke(new BasicStroke(width,
                        BasicStroke.CAP_ROUND,
                        BasicStroke.JOIN_ROUND));
                g.draw(new Line2D.Double(
                        tailX, tailY, screenX, screenY));
            }
        } finally {
            g.dispose();
        }
    }

    static void main() {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("SwingLoops - Starfield Warp");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new StarfieldWarp());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}