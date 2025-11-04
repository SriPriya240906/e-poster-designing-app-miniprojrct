package eposter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DraggableShape extends JComponent {
    private String type;
    private Color color;
    private Point initialClick;

    public DraggableShape(String type, Color color) {
        this.type = type;
        this.color = color;
        setSize(100, 100);
        enableDrag();
    }

    private void enableDrag() {
        addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                initialClick = e.getPoint();
            }
        });

        addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseDragged(MouseEvent e) {
                int x = getX() + e.getX() - initialClick.x;
                int y = getY() + e.getY() - initialClick.y;
                setLocation(x, y);
            }
        });
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(color);
        if ("circle".equals(type))
            g.fillOval(0, 0, getWidth(), getHeight());
        else
            g.fillRect(0, 0, getWidth(), getHeight());
    }
}
