package eposter;

import java.awt.*;
import java.awt.image.BufferedImage;

public class DraggableElement {

    private String text = null;
    private Font font;
    private Color color;
    private BufferedImage image = null;
    private String shapeType = null;
    private Point position = new Point(100, 100);
    private Dimension size = new Dimension(150, 80);
    private Point dragOffset = null;
    private boolean resizing = false;
    private int resizeMargin = 10;

    public DraggableElement(String text, Font font, Color color) {
        this.text = text;
        this.font = font;
        this.color = color;
    }

    public DraggableElement(String shapeType, Color color) {
        this.shapeType = shapeType;
        this.color = color;
        this.size = new Dimension(100, 100);
    }

    public DraggableElement(BufferedImage image) {
        this.image = image;
        this.size = new Dimension(200, 150);
    }

    public void setLocation(int x, int y) {
        position.setLocation(x, y);
    }

    public Rectangle getBounds() {
        return new Rectangle(position.x, position.y, size.width, size.height);
    }

    public boolean contains(Point p) {
        return getBounds().contains(p);
    }

    public boolean isInResizeCorner(Point p) {
        Rectangle bounds = getBounds();
        int x2 = bounds.x + bounds.width;
        int y2 = bounds.y + bounds.height;
        return (Math.abs(p.x - x2) <= resizeMargin && Math.abs(p.y - y2) <= resizeMargin);
    }

    public void startDrag(Point p) {
        if (isInResizeCorner(p)) {
            resizing = true;
        } else {
            dragOffset = new Point(p.x - position.x, p.y - position.y);
        }
    }

    public void stopDrag() {
        dragOffset = null;
        resizing = false;
    }

    public void dragTo(Point p, Rectangle designArea) {
        if (resizing) {
            int newWidth = Math.max(40, p.x - position.x);
            int newHeight = Math.max(40, p.y - position.y);
            size.setSize(newWidth, newHeight);
        } else if (dragOffset != null) {
            int newX = p.x - dragOffset.x;
            int newY = p.y - dragOffset.y;
            newX = Math.max(designArea.x, Math.min(newX, designArea.x + designArea.width - size.width));
            newY = Math.max(designArea.y, Math.min(newY, designArea.y + designArea.height - size.height));
            position.setLocation(newX, newY);
        }
    }

    public void draw(Graphics g) {
        if (image != null) {
            g.drawImage(image, position.x, position.y, size.width, size.height, null);
        } else if (shapeType != null) {
            g.setColor(color);
            if (shapeType.equals("Rectangle"))
                g.fillRect(position.x, position.y, size.width, size.height);
            else if (shapeType.equals("Circle"))
                g.fillOval(position.x, position.y, size.width, size.height);
        } else if (text != null) {
            g.setColor(color);
            g.setFont(font);
            g.drawString(text, position.x, position.y + size.height / 2);
        }

        // Draw resize corner
        g.setColor(Color.GRAY);
        g.fillRect(position.x + size.width - resizeMargin, position.y + size.height - resizeMargin, resizeMargin, resizeMargin);
    }

    public boolean isText() {
        return text != null;
    }

    public String getText() {
        return text;
    }

    public void setText(String newText) {
        this.text = newText;
    }

    public void increaseFontSize() {
        if (font != null) {
            font = font.deriveFont((float) (font.getSize() + 2));
        }
    }

    public void decreaseFontSize() {
        if (font != null && font.getSize() > 6) {
            font = font.deriveFont((float) (font.getSize() - 2));
        }
    }
}
