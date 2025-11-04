package eposter;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class FrontPage extends JFrame {

    public FrontPage() {
        setTitle("E-Poster Designer");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Gradient background panel
        JPanel gradientPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(255, 0, 128),
                        getWidth(), getHeight(), new Color(153, 51, 255));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        gradientPanel.setLayout(new GridBagLayout());

        JLabel title = new JLabel("E - POSTER DESIGNER");
        title.setFont(new Font("Segoe UI", Font.BOLD, 42));
        title.setForeground(Color.WHITE);

        JButton startButton = new JButton("Start Designing");
        startButton.setFont(new Font("Segoe UI", Font.BOLD, 20));
        startButton.setBackground(new Color(255, 255, 255));
        startButton.setForeground(new Color(128, 0, 128));
        startButton.setFocusPainted(false);
        startButton.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        startButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        startButton.addActionListener(e -> {
            new EPosterApp();
            dispose(); // close front page
        });

        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.add(title);
        content.add(Box.createVerticalStrut(40));
        content.add(startButton);

        gradientPanel.add(content);
        add(gradientPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FrontPage::new);
    }
}
