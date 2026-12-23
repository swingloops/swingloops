import java.awt.*;
import javax.swing.*;

public class XorDiamond extends JPanel {
    static final int N = 64, W = 450, H = 800;
    final boolean[][] cells = new boolean[N][2 * N + 1];
    private long start;
    private final Timer timer = new Timer(16, _ -> repaint());

    public XorDiamond() {
        setPreferredSize(new Dimension(W, H));
        setBackground(new Color(8, 10, 28));
        cells[0][N] = true;
        for (int row = 1; row < N; row++) {
            boolean[] prev = cells[row - 1];
            for (int x = 1; x < 2 * N; x++) {
                cells[row][x] = prev[x - 1] ^ prev[x + 1];
            }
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

    @Override protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics.create();
        try {
            double s = Math.min(getWidth() / (double) W, getHeight() / (double) H);
            g.translate((getWidth() - W * s) / 2, (getHeight() - H * s) / 2);
            g.scale(s, s);
            double t = (System.nanoTime() - start) / 1e9 % 12;
            double front = Math.min(67, Math.min(t, 12 - t) * 13.4);
            drawDiamond(g, front);
        } finally {
            g.dispose();
        }
    }

    void drawDiamond(Graphics2D g, double front) {
        for (int r = 0; r < N && r <= front; r++) {
            int y = 148 + 4 * r;
            Color base = Color.getHSBColor(.47f + .38f * r / (N - 1), .74f, 1f);
            for (int x = 1; x < 2 * N; x++) {
                if (!cells[r][x]) continue;
                int px = W / 2 + 3 * (x - N);
                for (int side = 0; side < (r == N - 1 ? 1 : 2); side++) {
                    int py = side == 0 ? y : H - y;
                    g.setColor(new Color(base.getRGB() & 0xffffff | 0x28000000, true));
                    g.fillRect(px - 4, py - 4, 8, 8);
                    g.setColor(front - r < 3 ? Color.WHITE : base);
                    g.fillRect(px - 2, py - 2, 4, 4);
                }
            }
        }
    }

    static void main() {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("SwingLoops 017 - XOR Diamond");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new XorDiamond());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
