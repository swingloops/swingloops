import java.awt.*;
import java.awt.geom.*;
import javax.swing.*;

public class VortexNeedleField extends JPanel {
    private static final int W = 450, H = 800, STEP = 20;
    private static final double CYCLE = 12.0;
    private final Timer timer = new Timer(16, _ -> repaint());
    private long start;

    public VortexNeedleField() {
        setPreferredSize(new Dimension(W, H));
        setBackground(new Color(6, 13, 25));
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
            double t = (System.nanoTime() - start) / 1e9;
            double phase = 2 * Math.PI * (t % CYCLE) / CYCLE;
            double ax = 225 + 100 * Math.cos(phase);
            double ay = 400 + 150 * Math.sin(phase);
            double bx = 225 - 100 * Math.cos(phase);
            double by = 400 - 150 * Math.sin(phase);

            for (int y = 160; y <= 640; y += STEP) {
                for (int x = 25; x <= 425; x += STEP) {
                    double dx = x - ax, dy = y - ay;
                    double ex = x - bx, ey = y - by;
                    double da = dx * dx + dy * dy + 300;
                    double db = ex * ex + ey * ey + 300;
                    // Sum two softened, oppositely rotating vortex fields.
                    double vx = -dy / da + ey / db + .002;
                    double vy = dx / da - ex / db;
                    double strength = Math.hypot(vx, vy);
                    double length = 5 + 11 * Math.tanh(strength * 75);
                    double angle = Math.atan2(vy, vx);
                    float hue = (float) ((angle / (2 * Math.PI) + 1) % 1);
                    g.setColor(Color.getHSBColor(hue, .6f, 1f));
                    Graphics2D needle = (Graphics2D) g.create();
                    try {
                        needle.translate(x, y);
                        needle.rotate(angle);
                        needle.setStroke(new BasicStroke(1.5f,
                                BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                        needle.draw(new Line2D.Double(-length / 2, 0, length / 2, 0));
                        Path2D tip = new Path2D.Double();
                        tip.moveTo(length / 2, 0);
                        tip.lineTo(length / 2 - 3.5, -2.5);
                        tip.lineTo(length / 2 - 3.5, 2.5);
                        tip.closePath();
                        needle.fill(tip);
                    } finally {
                        needle.dispose();
                    }
                }
            }

            g.setColor(new Color(240, 248, 255));
            g.fill(new Ellipse2D.Double(ax - 4, ay - 4, 8, 8));
            g.draw(new Ellipse2D.Double(bx - 5, by - 5, 10, 10));
        } finally {
            g.dispose();
        }
    }

    static void main() {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("SwingLoops - Vortex Needle Field");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new VortexNeedleField());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
