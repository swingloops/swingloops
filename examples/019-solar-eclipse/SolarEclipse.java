import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;
import java.util.Random;

public class SolarEclipse extends JPanel {
    static final Color SKY = new Color(8, 12, 32);
    final Timer timer = new Timer(16, _ -> repaint());
    long start;

    public SolarEclipse() {
        setPreferredSize(new Dimension(450, 800));
        setBackground(SKY);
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

    static Ellipse2D disk(double x, double radius) {
        return new Ellipse2D.Double(x - radius, -radius, 2*radius, 2*radius);
    }

    static Area sunlight(double x) {
        Area sun = new Area(disk(0, 115));
        sun.subtract(new Area(disk(x, 126)));
        return sun;
    }

    // The caller supplies a 450 by 800 logical canvas.
    static void drawFrame(Graphics2D canvas, double seconds) {
        Graphics2D g = (Graphics2D) canvas.create();
        try {
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            g.setColor(SKY);
            g.fillRect(0, 0, 450, 800);
            double phase = 2 * Math.PI * (seconds % 12) / 12;
            double c = Math.cos(phase);
            double x = 380 * c * c * c;
            double glow = Math.exp(-x*x / 1800);
            Random random = new Random(19);
            for (int i = 0; i < 210; i++) {
                int alpha = (int)((50 + 150*glow) *
                        (.7 + .3*Math.sin(phase*3 + i)));
                g.setColor(new Color(204, 228, 255, alpha));
                int size = 1 + i%3;
                g.fillOval(random.nextInt(450), random.nextInt(800), size, size);
            }
            g.translate(225, 400);
            g.setPaint(new RadialGradientPaint(0, 0, 220,
                    new float[]{0, .53f, .63f, 1},
                    new Color[]{Color.WHITE, new Color(255, 177, 65),
                        new Color(251, 106, 45, 115), new Color(255, 92, 28, 0)}));
            g.fill(disk(0, 220));
            for (int i = 0; i < 360; i++) {
                double a = i * Math.PI / 180;
                double length = 132 + glow * (18 + random.nextDouble()*52
                        + 11*Math.sin(7*a + 2*phase));
                double dx = Math.cos(a), dy = Math.sin(a);
                g.setColor(new Color(255, 221, 152, (int)(100*glow)));
                g.draw(new Line2D.Double(116*dx, 116*dy, length*dx, length*dy));
            }
            g.setColor(SKY);
            g.fill(disk(x, 126));
            g.setColor(new Color(255, 239, 184, (int)(255*glow)));
            g.setStroke(new BasicStroke(2.5f));
            g.draw(disk(x, 126));
            g.setPaint(new GradientPaint(0, -115, new Color(255, 253, 201),
                    0, 115, new Color(255, 131, 38)));
            g.fill(sunlight(x));
        } finally {
            g.dispose();
        }
    }

    @Override protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics.create();
        double s = Math.min(getWidth()/450.0, getHeight()/800.0);
        g.translate((getWidth()-450*s)/2, (getHeight()-800*s)/2);
        g.scale(s, s);
        drawFrame(g, (System.nanoTime()-start)/1e9);
        g.dispose();
    }

    static void main() {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("SwingLoops 019 - Solar Eclipse");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new SolarEclipse());
            frame.pack();
            frame.setVisible(true);
        });
    }
}
