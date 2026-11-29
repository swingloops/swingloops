import java.awt.*;
import java.awt.image.*;
import javax.swing.*;

public class MetaballFusion extends JPanel {
    private static final int W = 180, H = 320, COUNT = 5;
    private static final double CYCLE = 12.0;
    private final BufferedImage image =
            new BufferedImage(W, H, BufferedImage.TYPE_INT_RGB);
    private final int[] pixels =
            ((DataBufferInt) image.getRaster().getDataBuffer()).getData();
    private final double[] cx = new double[COUNT], cy = new double[COUNT];
    private final Timer timer = new Timer(33, _ -> repaint());
    private long start;

    public MetaballFusion() {
        setPreferredSize(new Dimension(450, 800));
        setBackground(new Color(6, 11, 24));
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

    private static double smooth(double a, double b, double x) {
        double u = Math.max(0, Math.min(1, (x - a) / (b - a)));
        return u * u * (3 - 2 * u);
    }

    private void render(double seconds) {
        double phase = 2 * Math.PI * (seconds % CYCLE) / CYCLE;
        for (int i = 0; i < COUNT; i++) {
            double offset = i * 2 * Math.PI / COUNT;
            cx[i] = W / 2.0 + 48 * Math.cos(phase + offset);
            cy[i] = H / 2.0 + 70 * Math.sin(2 * phase + offset);
        }

        for (int y = 0; y < H; y++) {
            for (int x = 0; x < W; x++) {
                double field = 0;
                for (int i = 0; i < COUNT; i++) {
                    double dx = x - cx[i], dy = y - cy[i];
                    field += 196.0 / (dx * dx + dy * dy + 1);
                }
                double fill = smooth(0.94, 1.06, field);
                double edge = Math.exp(-Math.pow((field - 1) / 0.12, 2));
                double inside = fill * (0.58 + 0.25 *
                        Math.sin(x * 0.035 + y * 0.02 + phase));
                int red = (int) Math.min(255, 6 + 48 * inside + 116 * edge);
                int green = (int) Math.min(255, 11 + 192 * inside + 150 * edge);
                int blue = (int) Math.min(255, 24 + 210 * inside + 170 * edge);
                pixels[y * W + x] = (red << 16) | (green << 8) | blue;
            }
        }
    }

    @Override protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        render((System.nanoTime() - start) / 1e9);
        Graphics2D g = (Graphics2D) graphics.create();
        try {
            double scale = Math.min(getWidth() / (double) W,
                                    getHeight() / (double) H);
            g.translate((getWidth() - W * scale) / 2,
                        (getHeight() - H * scale) / 2);
            g.scale(scale, scale);
            g.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                               RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            g.drawImage(image, 0, 0, null);
        } finally {
            g.dispose();
        }
    }

    static void main() {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("SwingLoops - Metaball Fusion");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new MetaballFusion());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}