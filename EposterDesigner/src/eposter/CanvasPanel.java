    package eposter;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;

public class CanvasPanel extends JPanel {

    private java.util.List<DraggableElement> elements = new ArrayList<>();
    private DraggableElement selectedElement = null;
    private BufferedImage backgroundImage = null;
    private Rectangle designArea = new Rectangle(100, 80, 700, 500); // Default design area

    public CanvasPanel() {
        setBackground(Color.WHITE);
        setLayout(null);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                selectedElement = getElementAt(e.getPoint());
                if (selectedElement != null) {
                    selectedElement.startDrag(e.getPoint());
                    repaint();
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if (selectedElement != null) {
                    selectedElement.stopDrag();
                    selectedElement = null;
                    repaint();
                }
            }
        });

        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                if (selectedElement != null) {
                    selectedElement.dragTo(e.getPoint(), designArea);
                    repaint();
                }
            }
        });
    }

    private DraggableElement getElementAt(Point p) {
        for (int i = elements.size() - 1; i >= 0; i--) {
            DraggableElement element = elements.get(i);
            if (element.contains(p)) return element;
        }
        return null;
    }

    public void addText(String text, Font font, Color color) {
        DraggableElement element = new DraggableElement(text, font, color);
        element.setLocation(designArea.x + 50, designArea.y + 50);
        elements.add(element);
        repaint();
    }

    public void addShape(String shapeType, Color color) {
        DraggableElement element = new DraggableElement(shapeType, color);
        element.setLocation(designArea.x + 100, designArea.y + 100);
        elements.add(element);
        repaint();
    }

    public void addImage(File file) {
        try {
            BufferedImage img = ImageIO.read(file);
            DraggableElement element = new DraggableElement(img);
            element.setLocation(designArea.x + 120, designArea.y + 100);
            elements.add(element);
            repaint();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading image!");
        }
    }

    public void addEmoji(String emoji) {
        Font font = new Font("Segoe UI Emoji", Font.PLAIN, 40);
        DraggableElement element = new DraggableElement(emoji, font, Color.BLACK);
        element.setLocation(designArea.x + 50, designArea.y + 50);
        elements.add(element);
        repaint();
    }

    public void deleteSelectedElement() {
        if (selectedElement != null) {
            elements.remove(selectedElement);
            selectedElement = null;
            repaint();
        }
    }

    public void applyTemplate(String type) {
        try {
            // Get absolute path to templates folder
            String basePath = new File("templates").getAbsolutePath() + File.separator;

            System.out.println("Looking for templates in: " + basePath); // Debug print

            switch (type) {
                case "Floral":
                    backgroundImage = ImageIO.read(new File(basePath + "floral.jpg"));
                    designArea = new Rectangle(200, 120, 600, 400);
                    break;
                case "Food":
                    backgroundImage = ImageIO.read(new File(basePath + "food.jpg"));
                    designArea = new Rectangle(180, 100, 650, 420);
                    break;
                case "Invitation":
                    backgroundImage = ImageIO.read(new File(basePath + "invitation.jpg"));
                    designArea = new Rectangle(150, 80, 700, 450);
                    break;
                case "Formal":
                    backgroundImage = ImageIO.read(new File(basePath + "Formal.jpg"));
                    designArea = new Rectangle(200, 120, 600, 400);
                    break;
                case "None":
                default:
                    backgroundImage = null;
                    designArea = new Rectangle(100, 80, 800, 500);
                    break;
            }

            if (backgroundImage == null) {
                JOptionPane.showMessageDialog(this, "⚠️ Template not found or image could not be loaded!");
            } else {
                JOptionPane.showMessageDialog(this, "✅ Template loaded successfully!");
            }

            repaint();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "❌ Error loading template: " + e.getMessage());
            e.printStackTrace();
        }
    }


    public void savePoster(File file) {
        try {
            BufferedImage image = new BufferedImage(getWidth(), getHeight(), BufferedImage.TYPE_INT_RGB);
            Graphics2D g2d = image.createGraphics();
            paint(g2d);
            g2d.dispose();
            ImageIO.write(image, "png", file);
            JOptionPane.showMessageDialog(this, "Poster saved successfully!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error saving poster!");
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw background/template
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), null);
        }

        // Highlight design area
        g.setColor(new Color(255, 105, 180, 70));
        g.fillRect(designArea.x, designArea.y, designArea.width, designArea.height);
        g.setColor(Color.DARK_GRAY);
        ((Graphics2D) g).setStroke(new BasicStroke(2));
        g.drawRect(designArea.x, designArea.y, designArea.width, designArea.height);

        // Draw all elements
        for (DraggableElement element : elements) {
            element.draw(g);
        }

        // Outline selected element
        if (selectedElement != null) {
            g.setColor(Color.RED);
            Rectangle bounds = selectedElement.getBounds();
            g.drawRect(bounds.x - 2, bounds.y - 2, bounds.width + 4, bounds.height + 4);
        }
    }
}
