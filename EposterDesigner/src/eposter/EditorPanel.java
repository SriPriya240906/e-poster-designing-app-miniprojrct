package eposter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class EditorPanel extends JPanel {
    private CanvasPanel canvas;

    public EditorPanel(EPosterApp app) {
        setLayout(new BorderLayout());

        // ==== TOP BAR ====
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(new Color(70, 0, 90));

        JButton back = new JButton("← Back to Home");
        back.setBackground(new Color(120, 60, 160));
        back.setForeground(Color.WHITE);
        back.setFocusPainted(false);
        back.addActionListener((ActionEvent e) -> app.show());
        top.add(back, BorderLayout.WEST);

        JLabel title = new JLabel("🎨 E-Poster Designer", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        top.add(title, BorderLayout.CENTER);

        add(top, BorderLayout.NORTH);

        // ==== LEFT TOOLBAR ====
        JPanel left = new JPanel();
        left.setBackground(new Color(20, 20, 40));
        left.setPreferredSize(new Dimension(200, 0));
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));

        String[] tools = {"Rectangle", "Circle", "Add Text", "Upload Image", "Background Color", "Download Poster"};
        JButton[] buttons = new JButton[tools.length];
        for (int i = 0; i < tools.length; i++) {
            buttons[i] = new JButton(tools[i]);
            buttons[i].setMaximumSize(new Dimension(160, 40));
            buttons[i].setAlignmentX(Component.CENTER_ALIGNMENT);
            buttons[i].setBackground(new Color(60, 0, 120));
            buttons[i].setForeground(Color.WHITE);
            buttons[i].setFocusPainted(false);
            buttons[i].setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
            buttons[i].setFont(new Font("Segoe UI", Font.BOLD, 14));
            left.add(Box.createVerticalStrut(10));
            left.add(buttons[i]);
        }

        add(left, BorderLayout.WEST);

        // ==== CANVAS ====
        canvas = new CanvasPanel();
        add(canvas, BorderLayout.CENTER);

        // ==== EVENT HANDLERS ====
        buttons[0].addActionListener(e -> canvas.addShapeAtCenter("RECT"));
        buttons[1].addActionListener(e -> canvas.addShapeAtCenter("CIRCLE"));
        buttons[2].addActionListener(e -> canvas.addShapeAtCenter("TEXT"));
        buttons[3].addActionListener(e -> canvas.addImageFromFile());
        buttons[4].addActionListener(e -> canvas.changeBackgroundColor());
        buttons[5].addActionListener(e -> canvas.savePoster());
    }
}
