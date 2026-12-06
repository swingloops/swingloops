import java.awt.*;
import java.awt.geom.Line2D;
import javax.swing.*;

public class BreathingCubeLattice extends JPanel {
    private static final int W = 450, H = 800;
    private static final double CYCLE = 12.0;
    private static final int[][] EDGES = {
        {0,1},{0,2},{0,4},{1,3},{1,5},{2,3},
        {2,6},{3,7},{4,5},{4,6},{5,7},{6,7}
    };
    private final Timer timer = new Timer(16, _ -> repaint());
    private long start;

    public BreathingCubeLattice() {
        setPreferredSize(new Dimension(W, H));
        setBackground(new Color(7, 12, 26));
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

    private static double[] rotate(double x, double y, double z,
                                   double yaw, double pitch) {
        double rx = x * Math.cos(yaw) + z * Math.sin(yaw);
        double rz = -x * Math.sin(yaw) + z * Math.cos(yaw);
        return new double[] {
            rx,
            y * Math.cos(pitch) - rz * Math.sin(pitch),
            y * Math.sin(pitch) + rz * Math.cos(pitch)
        };
    }

    @Override protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics.create();
        try {
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            double scale = Math.min(getWidth() / (double) W,
                                    getHeight() / (double) H);
            g.translate(getWidth() / 2.0, getHeight() / 2.0);
            g.scale(scale, scale);

            double seconds = (System.nanoTime() - start) / 1e9;
            double phase = 2 * Math.PI * (seconds % CYCLE) / CYCLE;
            double spacing = 57 + 19 * Math.sin(phase);
            double pitch = 0.45 + 0.2 * Math.sin(phase);
            double halfSize = 15;
            double[][] points = new double[8][];

            for (int iz = -1; iz <= 1; iz++) {
                for (int iy = -1; iy <= 1; iy++) {
                    for (int ix = -1; ix <= 1; ix++) {
                        for (int v = 0; v < 8; v++) {
                            double x = ix * spacing +
                                    ((v & 1) == 0 ? -halfSize : halfSize);
                            double y = iy * spacing +
                                    ((v & 2) == 0 ? -halfSize : halfSize);
                            double z = iz * spacing +
                                    ((v & 4) == 0 ? -halfSize : halfSize);
                            points[v] = rotate(x, y, z, phase, pitch);
                        }

                        float hue = (float) (0.48 + (iy + 1) * 0.075);
                        g.setColor(Color.getHSBColor(hue, 0.65f, 1f));

                        for (int[] edge : EDGES) {
                            double[] a = points[edge[0]], b = points[edge[1]];
                            // Orthographic projection: x and y become screen coordinates.
                            Line2D line = new Line2D.Double(a[0], a[1], b[0], b[1]);
                            float brightness = (float) Math.clamp(
                                    0.6 + (a[2] + b[2]) / 600, 0.2, 1.0);
                            g.setComposite(AlphaComposite.SrcOver.derive(
                                    brightness * 0.12f));
                            g.setStroke(new BasicStroke(6f,
                                    BasicStroke.CAP_ROUND,
                                    BasicStroke.JOIN_ROUND));
                            g.draw(line);
                            g.setComposite(AlphaComposite.SrcOver.derive(brightness));
                            g.setStroke(new BasicStroke(1.4f));
                            g.draw(line);
                        }
                    }
                }
            }
        } finally {
            g.dispose();
        }
    }

    static void main() {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("SwingLoops - Breathing Cube Lattice");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new BreathingCubeLattice());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
