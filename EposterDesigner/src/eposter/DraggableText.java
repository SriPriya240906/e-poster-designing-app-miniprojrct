package eposter;

import java.awt.*;
import javax.swing.*;

public class DraggableText extends DraggableElement {
    private JLabel label;

    public DraggableText(String text, int x, int y) {
        super("text", x, y, 150, 50);
        label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 18));
        label.setForeground(Color.BLACK);
        setLayout(new BorderLayout());
        add(label, BorderLayout.CENTER);
        setBackground(new Color(255, 255, 255, 0));
    }

    public void setText(String text) {
        label.setText(text);
    }

    public String getText() {
        return label.getText();
    }

    public void setFontStyle(Font font) {
        label.setFont(font);
    }

    public void setColor(Color c) {
        label.setForeground(c);
    }
}
