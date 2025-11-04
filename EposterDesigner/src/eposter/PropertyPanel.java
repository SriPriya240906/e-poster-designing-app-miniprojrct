 package eposter;

import javax.swing.*;
import java.awt.*;

public class PropertyPanel extends JPanel {
    public PropertyPanel(CanvasPanel canvas) {
        setPreferredSize(new Dimension(200, 0));
        setBackground(new Color(15, 15, 30));

        JLabel title = new JLabel("⚙ Properties");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        add(title);
    }
}
