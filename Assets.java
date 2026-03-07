/*
New Class for Itch.io publification
 */

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Assets {
    public static BufferedImage image(String path) {
        try {
            var in = Assets.class.getResourceAsStream("/" + path);
            if (in == null) throw new RuntimeException("Missing: " + path);
            return ImageIO.read(in);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
