import java.awt.*;
import java.awt.geom.Line2D;
import javax.swing.*;

public class RotatingMoire extends JPanel {
    private static final int WIDTH = 450;
    private static final int HEIGHT = 800;
    private static final int EXTENT = 700;
    private static final int SPACING = 11;
    private static final double CYCLE = 12.0;

    private final Timer timer = new Timer(16, _ -> repaint());
    private long startedAt;
    private int mode = 3;

    public RotatingMoire() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(new Color(9, 16, 29));

        for (int i = 1; i <= 3; i++) {
            final int selected = i;
            String action = "mode" + i;
            getInputMap(WHEN_IN_FOCUSED_WINDOW).put(
                    KeyStroke.getKeyStroke((char) ('0' + i)), action);
            getActionMap().put(action, new AbstractAction() {
                @Override
                public void actionPerformed(
                        java.awt.event.ActionEvent event) {
                    mode = selected;
                    repaint();
                }
            });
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

    private static void layer(Graphics2D parent,
                              double angle, Color color) {
        Graphics2D g = (Graphics2D) parent.create();
        try {
            g.rotate(angle);
            g.setColor(color);
            g.setStroke(new BasicStroke(3.5f));
            for (int x = -EXTENT; x <= EXTENT; x += SPACING) {
                g.draw(new Line2D.Double(
                        x, -EXTENT, x, EXTENT));
            }
        } finally {
            g.dispose();
        }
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
            double phase = 2 * Math.PI * (seconds % CYCLE) / CYCLE;
            double movingAngle = Math.toRadians(
                    10 + 7 * Math.sin(phase));

            layer(g, 0, new Color(62, 202, 226, 180));

            if (mode >= 2) {
                layer(g, mode == 2 ? Math.toRadians(10) : movingAngle,
                        new Color(244, 166, 123, 180));
            }
        } finally {
            g.dispose();
        }
    }

    static void main() {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("SwingLoops - Rotating Moire");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new RotatingMoire());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}