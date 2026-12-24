import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;
import java.util.Random;

public class ChristmasLightTree extends JPanel {
    static final double TAU = Math.PI * 2;
    static final Color GOLD = new Color(255, 210, 113);
    static final Color[] bulbs = {GOLD, new Color(255, 76, 100),
        new Color(54, 251, 182), new Color(105, 209, 255)};
    final Timer timer = new Timer(16, _ -> repaint());
    long start;

    public ChristmasLightTree() {
        setPreferredSize(new Dimension(450, 800));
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

    static void light(Graphics2D g, double x, double y, double r, Color c) {
        for (int k = 4; k >= 1; k--) {
            double a = r * k;
            g.setColor(new Color(c.getRed(), c.getGreen(), c.getBlue(),
                    k == 1 ? 255 : 100 / (k * k)));
            g.fill(new Ellipse2D.Double(x-a, y-a, 2*a, 2*a));
        }
    }

    static void title(Graphics2D g, String s, int y, int size, String font) {
        g.setFont(new Font(font, Font.BOLD, size));
        g.drawString(s, 225 - g.getFontMetrics().stringWidth(s) / 2, y);
    }

    static void drawFrame(Graphics2D g, double seconds) {
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        double t = seconds % 12 / 12;
        double phase = TAU * t;
        g.setPaint(new GradientPaint(0, 30, new Color(5, 10, 32),
                0, 800, new Color(10, 55, 68)));
        g.fillRect(0, 0, 450, 800);
        Random rng = new Random(25);
        for (int i = 0; i < 215; i++) {
            double x = rng.nextDouble()*450 + 12*Math.sin(phase + i);
            double y = (rng.nextDouble()*820 + 820*t*(1+i%2))%820 - 10;
            g.setColor(new Color(205, 236, 255, 60 + i%150));
            g.fill(new Ellipse2D.Double(x,y,1+i%3,1+i%3));
        }
        for (int j = 0; j < 3; j++) {
            g.setColor(new Color(84, 238, 214, 65));
            double r = 148 + j*16 + 4*Math.cos(phase*3);
            g.draw(new Ellipse2D.Double(225-r, 610-r*.19, 2*r, r*.38));
        }
        // Draw the far half first, then the near half.
        for (int pass = 0; pass < 2; pass++) {
            for (int i = 0; i < 1440; i++) {
                double u = Math.sqrt(i / 1440.0);
                double angle = TAU * 11 * u + phase;
                double radius = 158 * u;
                double z = Math.sin(angle);
                if ((z < 0) != (pass == 0)) continue;
                double x = 225 + radius * Math.cos(angle);
                double y = 210 + 385*u + .22*radius*z;
                boolean ornament = i%17 == 0;
                double pulse = 1 + .23*Math.cos(phase*4 - 35*u);
                double size = (ornament ? 3.8 : 1.35) * (1 + .36*z) * pulse;
                Color c = ornament ? bulbs[(i/17)%4] :
                        (z < 0 ? new Color(17, 128, 120) : new Color(66, 246, 176));
                light(g, x, y, size, c);
                if (ornament) light(g, x, y, size*.36, Color.WHITE);
            }
        }
        light(g,225,194,13+2*Math.cos(3*phase),GOLD);
        Path2D star = new Path2D.Double();
        for (int i=0; i<10; i++) {
            double a = i*Math.PI/5 - Math.PI/2;
            double r = (i%2 == 0 ? 28 : 12) + 2*Math.cos(3*phase);
            double x = 225 + r*Math.cos(a), y = 194 + r*Math.sin(a);
            if (i==0) star.moveTo(x,y);
            else star.lineTo(x,y);
        }
        star.closePath();
        g.setColor(GOLD);
        g.fill(star);
        light(g,225,194,5,Color.WHITE);
        title(g,"Merry Christmas",112,37,"Serif");
    }

    @Override protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics.create();
        double s = Math.min(getWidth()/450.0, getHeight()/800.0);
        g.translate((getWidth()-450*s)/2, (getHeight()-800*s)/2);
        g.scale(s,s);
        drawFrame(g, (System.nanoTime()-start)/1e9);
        g.dispose();
    }

    static void main() {
        SwingUtilities.invokeLater(() -> {
            JFrame f = new JFrame("SwingLoops - Christmas Light Tree");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.add(new ChristmasLightTree());
            f.pack();
            f.setLocationRelativeTo(null);
            f.setVisible(true);
        });
    }
}
