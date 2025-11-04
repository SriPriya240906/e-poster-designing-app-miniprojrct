package eposter;

import javax.swing.*;
import java.awt.*;

public class EPosterApp extends JFrame {

    private CanvasPanel canvasPanel;
    private ToolPanel toolPanel;

    public EPosterApp() {
        setTitle("🎨 E-Poster Designer");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1300, 750);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // 🌈 Gradient Header
        JPanel headerPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(
                        0, 0, new Color(255, 102, 178),
                        getWidth(), getHeight(), new Color(153, 102, 255)
                );
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        headerPanel.setPreferredSize(new Dimension(getWidth(), 60));
        headerPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JLabel titleLabel = new JLabel("✨ E-Poster Designer ✨");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        add(headerPanel, BorderLayout.NORTH);

        // 🎨 Canvas Area
        canvasPanel = new CanvasPanel();

        // 🧰 Sidebar Tools
        toolPanel = new ToolPanel(canvasPanel);

        // Split the UI
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, toolPanel, canvasPanel);
        splitPane.setDividerLocation(280);
        splitPane.setDividerSize(4);
        splitPane.setContinuousLayout(true);
        add(splitPane, BorderLayout.CENTER);

        // Set Visible
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FrontPage front = new FrontPage();
            front.setVisible(true);
        });
    }
}
