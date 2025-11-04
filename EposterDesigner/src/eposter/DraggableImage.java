package eposter;

import java.awt.*;
import java.awt.image.BufferedImage;

public class DraggableImage extends DraggableItem {
    private BufferedImage image;

    public DraggableImage(BufferedImage img) {
        this.image = img;
        this.width = Math.min(img.getWidth(), 300);
        this.height = Math.min(img.getHeight(), 300);
    }

    @Override
    public void draw(Graphics2D g2) {
        if (image != null) {
            g2.drawImage(image, x, y, width, height, null);
        } else {
            g2.setColor(Color.LIGHT_GRAY);
            g2.fillRect(x, y, width, height);
        }
    }

    @Override
    public boolean contains(Point p) {
        return new Rectangle(x, y, width, height).contains(p);
    }
}
