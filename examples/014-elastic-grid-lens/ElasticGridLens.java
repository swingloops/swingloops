import java.awt.*;
import java.awt.geom.*;
import javax.swing.*;

public class ElasticGridLens extends JPanel {
    private static final int W = 450, H = 800, STEP = 20;
    private static final double CYCLE = 12.0, RADIUS = 85, PUSH = 0.85;
    private final Timer timer = new Timer(16, _ -> repaint());
    private long start;

    public ElasticGridLens() {
        setPreferredSize(new Dimension(W, H));
        setBackground(new Color(7, 13, 26));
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

    private static Point2D warp(double x, double y, double cx, double cy) {
        double dx = x - cx, dy = y - cy;
        double influence = PUSH * Math.exp(
                -(dx * dx + dy * dy) / (2 * RADIUS * RADIUS));
        return new Point2D.Double(x + dx * influence, y + dy * influence);
    }

    static void drawFrame(Graphics2D parent, int width, int height, double seconds) {
        Graphics2D g = (Graphics2D) parent.create();
        try {
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            double scale = Math.min(width / (double) W, height / (double) H);
            g.translate((width - W * scale) / 2, (height - H * scale) / 2);
            g.scale(scale, scale);
            g.clipRect(0, 0, W, H);
            double phase = 2 * Math.PI * (seconds % CYCLE) / CYCLE;
            double cx = 225 + 90 * Math.cos(phase);
            double cy = 400 + 125 * Math.sin(2 * phase);

            for (int direction = 0; direction < 2; direction++) {
                for (int fixed = -80; fixed <= 880; fixed += STEP) {
                    Path2D path = new Path2D.Double();
                    for (int moving = -80; moving <= 880; moving += 4) {
                        double x = direction == 0 ? fixed : moving;
                        double y = direction == 0 ? moving : fixed;
                        Point2D point = warp(x, y, cx, cy);
                        if (moving == -80) path.moveTo(point.getX(), point.getY());
                        else path.lineTo(point.getX(), point.getY());
                    }
                    g.setColor(direction == 0
                            ? new Color(82, 218, 244) : new Color(179, 134, 252));
                    g.setComposite(AlphaComposite.SrcOver.derive(0.10f));
                    g.setStroke(new BasicStroke(5f));
                    g.draw(path);
                    g.setComposite(AlphaComposite.SrcOver.derive(0.8f));
                    g.setStroke(new BasicStroke(1f));
                    g.draw(path);
                }
            }
            g.setComposite(AlphaComposite.SrcOver);
            g.setColor(new Color(243, 248, 255));
            g.fill(new Ellipse2D.Double(cx - 4, cy - 4, 8, 8));
        } finally {
            g.dispose();
        }
    }

    @Override protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        drawFrame((Graphics2D) graphics, getWidth(), getHeight(),
                (System.nanoTime() - start) / 1e9);
    }

    static void main() {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("SwingLoops - Elastic Grid Lens");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new ElasticGridLens());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
