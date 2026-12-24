import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferByte;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;

public class RenderChristmas extends ChristmasLightTree {
    static void main(String[] args) {
        try {
            render(args[0]);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    static void render(String ff) throws Exception {
        Process p = new ProcessBuilder(ff, "-loglevel", "error", "-n", "-f", "rawvideo", "-pix_fmt", "bgr24", "-s", "720x1280", "-r", "30", "-i", "pipe:0", "-c:v", "libx264", "-preset", "veryfast", "-crf", "16", "-pix_fmt", "yuv420p", "-movflags", "+faststart", "ChristmasLightTree.mp4").redirectError(ProcessBuilder.Redirect.INHERIT).start();
        BufferedImage im = new BufferedImage(720, 1280, BufferedImage.TYPE_3BYTE_BGR);
        try (OutputStream out = p.getOutputStream()) {
            for (int i = 0; i < 720; i++) {
                Graphics2D g = im.createGraphics();
                g.scale(1.6, 1.6);
                drawFrame(g, i / 30.);
                if (i < 360 || i >= 660) {
                    g.setColor(new Color(7, 31, 49));
                    g.fillRoundRect(38, 661, 374, 43, 24, 24);
                    g.setColor(GOLD);
                    title(g, i < 90 ? "1,440 lights. One spiral." : i < 180 ? "Wider at the base" : i < 270 ? "radius = 158 * u;" : i < 360 ? "angle = TAU * 11 * u + phase;" : "Java Swing  /  Free source code", 689, 18, "Monospaced");
                }
                g.dispose();
                if (i == 420) ImageIO.write(im, "png", new File("preview.png"));
                out.write(((DataBufferByte) im.getRaster().getDataBuffer()).getData());
            }
        }
        if (p.waitFor() != 0) throw new IOException("Encoding failed");
    }
}
