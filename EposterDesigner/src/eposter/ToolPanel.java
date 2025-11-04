package eposter;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.io.File;

public class ToolPanel extends JPanel {

    private CanvasPanel canvas;

    public ToolPanel(CanvasPanel canvas) {
        this.canvas = canvas;

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setPreferredSize(new Dimension(250, 0));
        setBackground(new Color(40, 40, 70));
        setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("🎨 Design Tools");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(title);
        add(Box.createVerticalStrut(20));

        // ======= TEXT BUTTON =======
        JButton textButton = createStyledButton("📝 Add Text");
        textButton.addActionListener(e -> {
            String text = JOptionPane.showInputDialog("Enter your text:");
            if (text != null && !text.trim().isEmpty()) {
                Font font = new Font("Segoe UI", Font.BOLD, 24);
                Color color = JColorChooser.showDialog(this, "Choose Text Color", Color.BLACK);
                if (color == null) color = Color.BLACK;
                canvas.addText(text, font, color);
            }
        });
        add(textButton);

        // ======= FONT CHOOSER =======
        JButton fontButton = createStyledButton("🔤 Change Font");
        fontButton.addActionListener(e -> {
            if (canvas == null) return;
            String[] fonts = GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames();
            String selectedFont = (String) JOptionPane.showInputDialog(
                    this,
                    "Choose Font:",
                    "Font Selector",
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    fonts,
                    fonts[0]);
            if (selectedFont != null) {
                Font font = new Font(selectedFont, Font.BOLD, 28);
                canvas.addText("Sample Text", font, Color.BLACK);
            }
        });
        add(fontButton);

        // ======= SHAPES =======
        JButton shapeButton = createStyledButton("⬛ Add Shape");
        shapeButton.addActionListener(e -> {
            String[] shapes = {"Rectangle", "Circle"};
            String selected = (String) JOptionPane.showInputDialog(this, "Select shape:", "Shape Selector",
                    JOptionPane.PLAIN_MESSAGE, null, shapes, shapes[0]);
            if (selected != null) {
                Color color = JColorChooser.showDialog(this, "Choose Shape Color", Color.BLUE);
                if (color == null) color = Color.BLUE;
                canvas.addShape(selected, color);
            }
        });
        add(shapeButton);

        // ======= UPLOAD IMAGE =======
        JButton imageButton = createStyledButton("🖼️ Upload Image");
        imageButton.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                File selected = chooser.getSelectedFile();
                canvas.addImage(selected);
            }
        });
        add(imageButton);

        // ======= EMOJIS =======
        JButton emojiButton = createStyledButton("😀 Add Emoji");
        emojiButton.addActionListener(e -> {
            String[] emojis = {"😀", "🎉", "💐", "❤️", "🎓", "🍕", "🎵", "🌸"};
            String selected = (String) JOptionPane.showInputDialog(this, "Choose an emoji:", "Emoji Picker",
                    JOptionPane.PLAIN_MESSAGE, null, emojis, emojis[0]);
            if (selected != null) {
                canvas.addEmoji(selected);
            }
        });
        add(emojiButton);

        // ======= TEMPLATE SELECTOR =======
        JButton templateButton = createStyledButton("📄 Choose Template");
        templateButton.addActionListener(e -> {
            String[] templates = {"None", "Floral", "Food", "Invitation"};
            String selected = (String) JOptionPane.showInputDialog(this, "Select Template:", "Template Selector",
                    JOptionPane.PLAIN_MESSAGE, null, templates, templates[0]);
            if (selected != null) {
                canvas.applyTemplate(selected);
            }
        });
        add(templateButton);

        // ======= DELETE ELEMENT =======
        JButton deleteButton = createStyledButton("🗑️ Delete Element");
        deleteButton.addActionListener(e -> canvas.deleteSelectedElement());
        add(deleteButton);

        // ======= SAVE POSTER =======
        JButton saveButton = createStyledButton("💾 Save Poster");
        saveButton.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            chooser.setDialogTitle("Save Poster As...");
            if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                File file = chooser.getSelectedFile();
                canvas.savePoster(file);
            }
        });
        add(saveButton);
    }

    // Helper method for uniform button style
    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setFont(new Font("Segoe UI", Font.BOLD, 15));
        button.setBackground(new Color(70, 130, 180));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setMaximumSize(new Dimension(200, 40));

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(90, 150, 200));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(70, 130, 180));
            }
        });
        return button;
    }
}
