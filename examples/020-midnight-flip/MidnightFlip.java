import java.awt.*;
import javax.swing.*;

public class MidnightFlip extends JPanel {
    static final Color INK = new Color(10, 14, 29);
    static final Color MINT = new Color(100, 245, 210);
    static final Color GOLD = new Color(255, 205, 104);
    final Timer timer = new Timer(16, _ -> repaint());
    long start;

    public MidnightFlip() {
        setPreferredSize(new Dimension(450, 800));
        setBackground(INK);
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

    static void text(Graphics2D g, String s, int x, int y, int size, Color color) {
        g.setFont(new Font("SansSerif", Font.BOLD, size));
        g.setColor(color);
        g.drawString(s, x - g.getFontMetrics().stringWidth(s)/2, y);
    }

    static void half(Graphics2D parent, int digit, boolean top, double scale, Color ink) {
        if (scale < .001) return;
        Graphics2D g = (Graphics2D) parent.create();
        g.scale(1, scale);
        g.clipRect(-70, top ? -82 : 0, 140, 82);
        g.setColor(top ? new Color(44, 55, 82) : new Color(34, 43, 67));
        g.fillRoundRect(-70, -82, 140, 164, 24, 24);
        text(g, Integer.toString(digit), 0, 52, 144, ink);
        g.setColor(new Color(0, 0, 0, (int)(145*(1-scale))));
        g.fillRect(-70, -82, 140, 164);
        g.dispose();
    }

    static void flip(Graphics2D parent, int x, int y, int old, int next,
                     double p, Color ink) {
        Graphics2D g = (Graphics2D) parent.create();
        g.translate(x, y);
        half(g, next, true, 1, ink);
        half(g, old, false, 1, ink);
        double height = Math.cos(Math.PI * p);
        if (old == next) half(g, old, true, 1, ink);
        else if (height > 0) half(g, old, true, height, ink);
        else half(g, next, false, -height, ink);
        g.setColor(INK);
        g.fillRect(-70, -2, 140, 4);
        for (int pin : new int[]{-68, 60}) {
            g.setColor(new Color(117, 132, 160));
            g.fillRoundRect(pin, -8, 8, 16, 5, 5);
        }
        g.dispose();
    }

    static int value(int seconds, int row) {
        int divisor = row == 0 ? 3600 : row == 1 ? 60 : 1;
        return seconds / divisor % (row == 0 ? 24 : 60);
    }

    static void drawFrame(Graphics2D g, double seconds) {
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(INK);
        g.fillRect(0, 0, 450, 800);
        double t = seconds % 12;
        int tick = Math.min(10, (int)t);
        int now = 86390 + tick;
        double p = Math.max(0, (t - tick - .6) / .4);
        if (tick == 10) p = 0;
        Color ink = tick == 10 ? GOLD : MINT;
        text(g, tick == 10 ? "HAPPY NEW YEAR" : "MIDNIGHT FLIP", 225, 88, 27, ink);
        String[] labels = {"HH", "MM", "SS"};
        for (int r = 0; r < 3; r++) {
            int y = 203 + 183*r;
            int a = value(now, r), b = value(now+1, r);
            flip(g, 132, y, a/10, b/10, p, ink);
            flip(g, 282, y, a%10, b%10, p, ink);
            text(g, labels[r], 383, y+6, 16, ink);
        }
        text(g, tick == 10 ? "01 JAN 2027" : "31 DEC 2026", 225, 704, 19, ink);
        if (t >= 10) {
            for (int i = 0; i < 72; i++) {
                double a = i*2.4;
                double d = (t-10)*(130 + i%7*41);
                int x = (int)(225 + d*Math.cos(a));
                int y = (int)(385 + d*Math.sin(a) + 75*(t-10)*(t-10));
                g.setColor(i%2 == 0 ? MINT : GOLD);
                g.fillRect(x, y, 4, 8);
            }
        }
        double fade = Math.max(0, 1 - Math.min(t, 12-t)*4);
        g.setColor(new Color(10, 14, 29, (int)(255*fade)));
        g.fillRect(0, 0, 450, 800);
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
            JFrame frame = new JFrame("SwingLoops 020 - Midnight Flip");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new MidnightFlip());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
