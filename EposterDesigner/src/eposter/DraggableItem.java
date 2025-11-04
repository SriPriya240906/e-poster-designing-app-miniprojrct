package eposter;

import java.awt.*;
import java.awt.geom.Rectangle2D;

public abstract class DraggableItem {
    protected int x = 0, y = 0, width = 80, height = 40;
    protected boolean resizing = false;

    public abstract void draw(Graphics2D g2);
    public abstract boolean contains(Point p);

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    public Rectangle getResizeHandleBounds() {
        // small square at bottom-right
        return new Rectangle(x + width - 8, y + height - 8, 12, 12);
    }

    public void setPosition(int nx, int ny) { this.x = nx; this.y = ny; }
    public int getX() { return x; }
    public int getY() { return y; }
    public void setSize(int w, int h) { this.width = w; this.height = h; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public void setResizing(boolean r) { this.resizing = r; }
    public boolean isResizing() { return resizing; }

    // utility to draw centered string within bounds (for shapes)
    protected void drawCenteredString(Graphics2D g2, String text, Rectangle r) {
        FontMetrics fm = g2.getFontMetrics();
        Rectangle2D rect = fm.getStringBounds(text, g2);
        int textHeight = (int) rect.getHeight();
        int textWidth = (int) rect.getWidth();
        int tx = r.x + (r.width - textWidth) / 2;
        int ty = r.y + (r.height - textHeight) / 2 + fm.getAscent();
        g2.drawString(text, tx, ty);
    }
}
