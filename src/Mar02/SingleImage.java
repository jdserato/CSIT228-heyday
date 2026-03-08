package Mar02;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class SingleImage {
    public static void main(String[] args) {
        try {
            BufferedImage image = ImageIO.read(new File("input.jfif"));
            long begin = System.currentTimeMillis();
            for (int y = 0; y < image.getHeight(); y++) {
                for (int x = 0; x < image.getWidth(); x++) {
                    int rgb = image.getRGB(x, y);
                    int r = (rgb >> 16) & 0xFF;
                    int g = (rgb >> 8) & 0xFF;
                    int b = rgb & 0xFF;
                    int gray = (r + g + b) / 3;
                    int newRGB = (r << 16) | (gray << 8) | gray;
                    image.setRGB(x, y, newRGB);
                }
            }
            long end = System.currentTimeMillis();
            ImageIO.write(image, "jpg", new File("output.jpg"));
            System.out.println("TIME = " + (end-begin));
        } catch (IOException e) {
            System.out.println("Error reading image");
        }
    }
}
