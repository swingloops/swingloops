import java.awt.*;
import java.awt.geom.*;
import javax.swing.*;

public class BezierLightPainter extends JPanel {
    private static final int W = 450, H = 800, SAMPLES = 240;
    private static final double CYCLE = 12.0;
    private final Timer timer = new Timer(16, _ -> repaint());
    private long start;

    public BezierLightPainter() {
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

    private static Point2D mix(Point2D a, Point2D b, double u) {
        return new Point2D.Double(
                a.getX() + (b.getX() - a.getX()) * u,
                a.getY() + (b.getY() - a.getY()) * u);
    }

    private static Point2D curve(Point2D a, Point2D b, Point2D c, double u) {
        return mix(mix(a, b, u), mix(b, c, u), u);
    }

    private static void dot(Graphics2D g, Point2D p, double radius) {
        g.fill(new Ellipse2D.Double(p.getX() - radius,
                p.getY() - radius, 2 * radius, 2 * radius));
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

            Point2D a = new Point2D.Double(65, 600);
            Point2D b = new Point2D.Double(390, 160);
            Point2D c = new Point2D.Double(330, 620);
            double seconds = (System.nanoTime() - start) / 1e9;
            double phase = 2 * Math.PI * (seconds % CYCLE) / CYCLE;
            double u = (1 - Math.cos(phase)) / 2;
            Point2D left = mix(a, b, u), right = mix(b, c, u);
            Point2D pen = mix(left, right, u);

            g.setColor(new Color(70, 91, 119));
            g.setStroke(new BasicStroke(1f));
            g.draw(new Line2D.Double(a, b));
            g.draw(new Line2D.Double(b, c));

            // A dim preview of the complete quadratic Bezier curve.
            Path2D preview = new Path2D.Double();
            preview.moveTo(a.getX(), a.getY());
            preview.quadTo(b.getX(), b.getY(), c.getX(), c.getY());
            g.setColor(new Color(42, 67, 94));
            g.setStroke(new BasicStroke(2f));
            g.draw(preview);

            for (int i = 0; i < SAMPLES; i++) {
                double v = i / (double) SAMPLES;
                if (v >= u) break;
                Point2D p = curve(a, b, c, v);
                Point2D q = curve(a, b, c, Math.min(u, (i + 1.0) / SAMPLES));
                g.setColor(Color.getHSBColor((float) (0.48 + v * .32), .65f, 1f));
                Line2D segment = new Line2D.Double(p, q);
                g.setComposite(AlphaComposite.SrcOver.derive(.13f));
                g.setStroke(new BasicStroke(9f, BasicStroke.CAP_ROUND,
                        BasicStroke.JOIN_ROUND));
                g.draw(segment);
                g.setComposite(AlphaComposite.SrcOver);
                g.setStroke(new BasicStroke(2f));
                g.draw(segment);
            }

            g.setColor(new Color(255, 208, 110));
            g.setStroke(new BasicStroke(1.5f));
            g.draw(new Line2D.Double(left, right));
            dot(g, left, 4);
            dot(g, right, 4);
            g.setColor(new Color(157, 187, 214));
            dot(g, a, 4);
            dot(g, b, 4);
            dot(g, c, 4);
            g.setColor(new Color(246, 250, 255));
            dot(g, pen, 6);
        } finally {
            g.dispose();
        }
    }

    static void main() {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("SwingLoops - Bezier Light Painter");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new BezierLightPainter());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
