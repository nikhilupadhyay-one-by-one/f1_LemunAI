
import java.awt.*;
import java.awt.event.*;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryUsage;
import java.util.Locale;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import com.sun.management.OperatingSystemMXBean;

public class HomeScreen extends JFrame {

    private static final Color BACKGROUND =
        new Color(20, 23, 32);

    private static final Color PANEL =
        new Color(30, 35, 48);

    private static final Color ACCENT =
        new Color(105, 135, 230);

    private static final Color TEXT =
        new Color(235, 238, 245);

    private Dashboard dashboard;

    public HomeScreen() {

        super("NOVA - Home Screen");

        System.out.println("NOVA Platform: " + PlatformDetector.detectPlatform());

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 650);
        setMinimumSize(new Dimension(800, 550));
        setLocationRelativeTo(null);

        dashboard = new Dashboard();
        setContentPane(dashboard);

        setVisible(true);
        dashboard.startMonitoring();
    }

    // =========================================
    // DASHBOARD
    // =========================================

    class Dashboard extends JPanel {

        private OperatingSystemMXBean osBean;

        private double cpuUsage = -1;
        private long ramUsed = -1;

        private MetricTile cpuTile;
        private MetricTile gpuTile;
        private MetricTile npuTile;
        private MetricTile ramTile;

        private Timer monitorTimer;

        Dashboard() {

            setBackground(BACKGROUND);
            setLayout(new GridBagLayout());
            setBorder(new EmptyBorder(30, 30, 30, 30));

            try {
                osBean = (OperatingSystemMXBean)
                    ManagementFactory.getOperatingSystemMXBean();
            } catch (RuntimeException | LinkageError e) {
                osBean = null;
            }

            buildInterface();
        }

        private void buildInterface() {

            // LEFT SIDE
            JPanel leftStack = new JPanel(
                new GridLayout(2, 1, 0, 12)
            );

            leftStack.setOpaque(false);

            JPanel hardwarePanel = createHardwarePanel();
            JPanel toolsPanel = createToolsPanel();

            leftStack.add(hardwarePanel);
            leftStack.add(toolsPanel);

            // RIGHT SIDE
            JPanel welcomePanel = createWelcomePanel();

            // MAIN GRID

            GridBagConstraints gbc =
                new GridBagConstraints();

            gbc.fill = GridBagConstraints.BOTH;
            gbc.gridy = 0;
            gbc.gridx = 0;
            gbc.weightx = 0.25;
            gbc.weighty = 1;

            gbc.insets = new Insets(0, 0, 0, 12);

            add(leftStack, gbc);

            gbc.gridx = 1;
            gbc.weightx = 0.75;
            gbc.insets = new Insets(0, 0, 0, 0);

            add(welcomePanel, gbc);
        }

        // =====================================
        // HARDWARE PANEL
        // =====================================

        private JPanel createHardwarePanel() {

            RoundedPanel panel =
                new RoundedPanel(PANEL, 18);

            panel.setLayout(new BorderLayout(0, 12));
            panel.setBorder(new EmptyBorder(15, 15, 15, 15));

            JLabel heading = new JLabel("SYSTEM");

            heading.setForeground(ACCENT);
            heading.setFont(
                new Font("Arial", Font.BOLD, 17)
            );

            panel.add(heading, BorderLayout.NORTH);

            JPanel grid = new JPanel(
                new GridLayout(2, 2, 10, 10)
            );

            grid.setOpaque(false);

            cpuTile = new MetricTile("CPU", "Loading...");
            gpuTile = new MetricTile("GPU", "N/A");
            npuTile = new MetricTile("NPU", "N/A");
            ramTile = new MetricTile("RAM (HEAP)", "Loading...");

            grid.add(cpuTile);
            grid.add(gpuTile);
            grid.add(npuTile);
            grid.add(ramTile);

            panel.add(grid, BorderLayout.CENTER);

            return panel;
        }

        // =====================================
        // TOOLS PANEL
        // =====================================

        private JPanel createToolsPanel() {

            RoundedPanel panel =
                new RoundedPanel(PANEL, 18);

            panel.setLayout(new BoxLayout(
                panel, BoxLayout.Y_AXIS
            ));

            panel.setBorder(new EmptyBorder(20, 15, 20, 15));

            JLabel heading = new JLabel("TOOLS");

            heading.setForeground(ACCENT);
            heading.setFont(
                new Font("Arial", Font.BOLD, 17)
            );

            heading.setAlignmentX(Component.LEFT_ALIGNMENT);

            panel.add(heading);
            panel.add(Box.createVerticalStrut(25));

            RoundButton notepad =
                new RoundButton("Notepad");

            RoundButton wifi =
                new RoundButton("Wi-Fi");

            notepad.addActionListener(e ->
                showMessage("Notepad selected")
            );

            wifi.addActionListener(e ->
                showMessage("Wi-Fi selected")
            );

            notepad.setAlignmentX(Component.LEFT_ALIGNMENT);
            wifi.setAlignmentX(Component.LEFT_ALIGNMENT);

            panel.add(notepad);
            panel.add(Box.createVerticalStrut(18));
            panel.add(wifi);

            return panel;
        }

        // =====================================
        // WELCOME PANEL
        // =====================================

        private JPanel createWelcomePanel() {

            RoundedPanel panel =
                new RoundedPanel(PANEL, 20);

            panel.setLayout(new BoxLayout(
                panel, BoxLayout.Y_AXIS
            ));

            panel.setBorder(
                new EmptyBorder(45, 40, 35, 40)
            );

            JLabel welcome = new JLabel("Welcome");

            welcome.setForeground(TEXT);
            welcome.setFont(
                new Font("Arial", Font.BOLD, 40)
            );

            welcome.setAlignmentX(Component.LEFT_ALIGNMENT);

            panel.add(welcome);
            panel.add(Box.createVerticalStrut(12));

            JPanel accentLine = new JPanel();

            accentLine.setBackground(ACCENT);
            accentLine.setMaximumSize(
                new Dimension(75, 4)
            );

            accentLine.setAlignmentX(Component.LEFT_ALIGNMENT);

            panel.add(accentLine);
            panel.add(Box.createVerticalStrut(35));

            RoundButton local = new RoundButton("1.   LOCAL");
            RoundButton online =
                new RoundButton("2.   ONLINE (API needed)");
            RoundButton music = new RoundButton("3.   MUSIC");

            local.addActionListener(e ->
                showMessage("Local mode selected")
            );

            online.addActionListener(e ->
                showMessage("Online mode selected")
            );

            music.addActionListener(e ->
                showMessage("Music selected")
            );

            addWelcomeButton(panel, local);
            addWelcomeButton(panel, online);
            addWelcomeButton(panel, music);

            panel.add(Box.createVerticalGlue());

            JLabel footer = new JLabel("POWERED BY JAVA SWING");

            footer.setForeground(Color.GRAY);
            footer.setFont(
                new Font("Arial", Font.PLAIN, 11)
            );

            footer.setAlignmentX(Component.LEFT_ALIGNMENT);

            panel.add(footer);

            return panel;
        }

        private void addWelcomeButton(
            JPanel panel,
            JButton button
        ) {

            button.setAlignmentX(Component.LEFT_ALIGNMENT);

            panel.add(button);
            panel.add(Box.createVerticalStrut(18));
        }

        // =====================================
        // RESOURCE MONITOR
        // =====================================

        void startMonitoring() {

            monitorTimer = new Timer(1000, e ->
                updateStats()
            );

            updateStats();
            monitorTimer.start();
        }

        private void updateStats() {

            if (osBean != null) {

                try {

                    double load = osBean.getProcessCpuLoad();

                    cpuUsage = load >= 0
                        ? load * 100.0
                        : -1;

                } catch (RuntimeException | LinkageError e) {
                    cpuUsage = -1;
                }
            }

            try {

                MemoryUsage heap =
                    ManagementFactory.getMemoryMXBean()
                        .getHeapMemoryUsage();

                ramUsed = heap.getUsed();

            } catch (RuntimeException | LinkageError e) {
                ramUsed = -1;
            }

            cpuTile.setValue(
                cpuUsage >= 0
                    ? String.format(Locale.ROOT, "%.1f%%", cpuUsage)
                    : "N/A"
            );

            ramTile.setValue(
                ramUsed >= 0
                    ? String.format(
                        Locale.ROOT,
                        "%.1f MB",
                        ramUsed / (1024.0 * 1024.0)
                    )
                    : "N/A"
            );
        }

        // =====================================
        // MESSAGE DIALOG
        // =====================================

        private void showMessage(String message) {

            JOptionPane.showMessageDialog(
                this,
                message,
                "NOVA",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    // =========================================
    // CUSTOM ROUNDED PANEL
    // =========================================

    static class RoundedPanel extends JPanel {

        private final Color color;
        private final int radius;

        RoundedPanel(Color color, int radius) {

            this.color = color;
            this.radius = radius;

            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setColor(color);

            g2.fillRoundRect(
                0, 0,
                getWidth(), getHeight(),
                radius, radius
            );

            g2.dispose();

            super.paintComponent(g);
        }
    }

    // =========================================
    // HARDWARE TILE
    // =========================================

    static class MetricTile extends RoundedPanel {

        private final JLabel valueLabel;

        MetricTile(String title, String initialValue) {

            super(new Color(55, 65, 90), 12);

            setLayout(new BorderLayout(0, 6));

            setBorder(new EmptyBorder(10, 10, 10, 10));

            JLabel titleLabel = new JLabel(title);

            titleLabel.setForeground(TEXT);
            titleLabel.setFont(
                new Font("Arial", Font.BOLD, 12)
            );

            valueLabel = new JLabel(initialValue);

            valueLabel.setForeground(
                new Color(190, 205, 245)
            );

            valueLabel.setFont(
                new Font("Arial", Font.PLAIN, 13)
            );

            add(titleLabel, BorderLayout.NORTH);
            add(valueLabel, BorderLayout.CENTER);
        }

        void setValue(String value) {
            valueLabel.setText(value);
        }
    }

    // =========================================
    // CUSTOM BUTTON
    // =========================================

    static class RoundButton extends JButton {

        RoundButton(String text) {

            super(text);

            setFont(new Font("Arial", Font.BOLD, 14));
            setForeground(TEXT);

            setBackground(new Color(55, 65, 90));

            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setOpaque(false);

            setHorizontalAlignment(SwingConstants.LEFT);

            setBorder(new EmptyBorder(16, 18, 16, 18));

            setMaximumSize(new Dimension(
                Integer.MAX_VALUE, 58
            ));

            setCursor(
                Cursor.getPredefinedCursor(
                    Cursor.HAND_CURSOR
                )
            );

            addMouseListener(new MouseAdapter() {

                public void mouseEntered(MouseEvent e) {
                    setBackground(new Color(75, 90, 125));
                    repaint();
                }

                public void mouseExited(MouseEvent e) {
                    setBackground(new Color(55, 65, 90));
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setColor(getBackground());

            g2.fillRoundRect(
                0, 0,
                getWidth(), getHeight(),
                12, 12
            );

            g2.dispose();

            super.paintComponent(g);
        }
    }

    // =========================================
    // MAIN
    // =========================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
            new HomeScreen()
        );
    }
}
