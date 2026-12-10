import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

class CheckAuth {
    /**
     * Temporary development stub.
     * Replace this with your real authentication service before release.
     * Returning true here does NOT authenticate or protect the application.
     */
    static boolean check() {
        return true;
    }
}

class Userinterface {
    private static final Color APP_BG = new Color(245, 247, 251);
    private static final Color SIDEBAR_BG = new Color(25, 31, 45);
    private static final Color ACCENT = new Color(88, 101, 242);
    private static final Color TEXT = new Color(35, 42, 56);
    private static final Color MUTED = new Color(111, 120, 137);
    private static final Color CARD_BG = Color.WHITE;

    private static final CardLayout CARD_LAYOUT = new CardLayout();
    private static final JPanel PAGE_CONTAINER = new JPanel(CARD_LAYOUT);
    private static JLabel statusLabel;

    static void GUI() {
        JFrame frame = new JFrame("LemunAI");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setMinimumSize(new Dimension(960, 640));
        frame.setSize(1180, 760);
        frame.setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(APP_BG);
        root.add(createSidebar(), BorderLayout.WEST);

        PAGE_CONTAINER.setBackground(APP_BG);
        PAGE_CONTAINER.add(createHomePage(), "home");
        PAGE_CONTAINER.add(createFeaturePage(
                "Local workspace",
                "Run and manage your local LemunAI tools. This is where local model and file integrations can be connected.",
                "Local services are not connected yet."), "local");
        PAGE_CONTAINER.add(createFeaturePage(
                "Online workspace",
                "Connect an API provider to use online AI services. Keep API keys in a secure backend or environment variable, not in the GUI source code.",
                "No online API is configured yet."), "online");
        PAGE_CONTAINER.add(createFeaturePage(
                "Music",
                "A dedicated space for your music experience. Connect an audio library or playback service when you are ready.",
                "Music playback is not connected yet."), "music");

        JPanel mainArea = new JPanel(new BorderLayout());
        mainArea.setOpaque(false);
        mainArea.setBorder(new EmptyBorder(26, 30, 18, 30));
        mainArea.add(createTopBar(), BorderLayout.NORTH);
        mainArea.add(PAGE_CONTAINER, BorderLayout.CENTER);
        mainArea.add(createFooter(), BorderLayout.SOUTH);

        root.add(mainArea, BorderLayout.CENTER);
        frame.setContentPane(root);
        frame.setVisible(true);
    }

    private static JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(225, 0));
        sidebar.setBackground(SIDEBAR_BG);
        sidebar.setBorder(new EmptyBorder(28, 18, 22, 18));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        JLabel brand = new JLabel("◈  LemunAI");
        brand.setForeground(Color.WHITE);
        brand.setFont(new Font("SansSerif", Font.BOLD, 23));
        brand.setBorder(new EmptyBorder(0, 7, 34, 0));
        brand.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(brand);

        JLabel navHeading = new JLabel("WORKSPACE");
        navHeading.setForeground(new Color(145, 154, 174));
        navHeading.setFont(new Font("SansSerif", Font.BOLD, 10));
        navHeading.setBorder(new EmptyBorder(0, 9, 12, 0));
        navHeading.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(navHeading);

        sidebar.add(createNavButton("Home", "home"));
        sidebar.add(Box.createVerticalStrut(7));
        sidebar.add(createNavButton("Local", "local"));
        sidebar.add(Box.createVerticalStrut(7));
        sidebar.add(createNavButton("Online", "online"));
        sidebar.add(Box.createVerticalStrut(7));
        sidebar.add(createNavButton("Music", "music"));

        sidebar.add(Box.createVerticalGlue());

        JLabel version = new JLabel("LEMUNAI  •  Desktop");
        version.setForeground(new Color(145, 154, 174));
        version.setFont(new Font("SansSerif", Font.PLAIN, 11));
        version.setBorder(new EmptyBorder(0, 8, 0, 0));
        version.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(version);
        return sidebar;
    }

    private static JButton createNavButton(String text, String page) {
        JButton button = new JButton("   " + text);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setFont(new Font("SansSerif", Font.PLAIN, 14));
        button.setForeground(new Color(225, 229, 238));
        button.setBackground(SIDEBAR_BG);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(12, 8, 12, 8));
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setCursor(java.awt.Cursor.getPredefinedCursor(java.awt.Cursor.HAND_CURSOR));
        button.addActionListener(e -> showPage(page));
        return button;
    }

    private static JPanel createTopBar() {
        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        top.setBorder(new EmptyBorder(0, 0, 24, 0));

        JPanel heading = new JPanel();
        heading.setOpaque(false);
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));

        JLabel eyebrow = new JLabel("YOUR AI WORKSPACE");
        eyebrow.setForeground(ACCENT);
        eyebrow.setFont(new Font("SansSerif", Font.BOLD, 10));

        JLabel title = new JLabel("Welcome to LemunAI");
        title.setForeground(TEXT);
        title.setFont(new Font("SansSerif", Font.BOLD, 27));
        title.setBorder(new EmptyBorder(5, 0, 0, 0));

        heading.add(eyebrow);
        heading.add(title);
        top.add(heading, BorderLayout.WEST);

        JLabel ready = new JLabel("●  READY");
        ready.setForeground(new Color(35, 145, 94));
        ready.setFont(new Font("SansSerif", Font.BOLD, 11));
        ready.setBorder(new EmptyBorder(8, 13, 8, 13));
        ready.setOpaque(true);
        ready.setBackground(new Color(229, 246, 237));
        top.add(ready, BorderLayout.EAST);
        return top;
    }

    private static JPanel createHomePage() {
        JPanel page = new JPanel(new BorderLayout(0, 22));
        page.setOpaque(false);

        JPanel intro = new JPanel();
        intro.setOpaque(false);
        intro.setLayout(new BoxLayout(intro, BoxLayout.Y_AXIS));

        JLabel introTitle = new JLabel("What would you like to do?");
        introTitle.setForeground(TEXT);
        introTitle.setFont(new Font("SansSerif", Font.BOLD, 18));

        JLabel introText = new JLabel("Choose a workspace to get started.");
        introText.setForeground(MUTED);
        introText.setFont(new Font("SansSerif", Font.PLAIN, 13));
        introText.setBorder(new EmptyBorder(5, 0, 17, 0));

        intro.add(introTitle);
        intro.add(introText);
        intro.add(createHardwarePanel());

        JPanel modules = new JPanel(new GridLayout(1, 3, 16, 0));
        modules.setOpaque(false);
        modules.add(createModuleCard(
                "01", "Local", "Use local tools and models on this device.",
                "Open Local", () -> showPage("local")));
        modules.add(createModuleCard(
                "02", "Online", "Connect to an online AI service using an API.",
                "Open Online", () -> showPage("online")));
        modules.add(createModuleCard(
                "03", "Music", "Open your music and audio workspace.",
                "Open Music", () -> showPage("music")));

        page.add(intro, BorderLayout.NORTH);
        page.add(modules, BorderLayout.CENTER);
        return page;
    }

    private static JPanel createHardwarePanel() {
        JPanel panel = new JPanel(new GridLayout(1, 4, 12, 0));
        panel.setOpaque(false);
        panel.add(createMetricCard("CPU", "Not detected"));
        panel.add(createMetricCard("GPU", "Not detected"));
        panel.add(createMetricCard("NPU", "Not detected"));
        panel.add(createMetricCard("RAM", "Not detected"));
        return panel;
    }

    private static JPanel createMetricCard(String name, String value) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(CARD_BG);
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(229, 233, 241), 1, true),
                new EmptyBorder(12, 14, 12, 14)));

        JLabel label = new JLabel(name);
        label.setForeground(MUTED);
        label.setFont(new Font("SansSerif", Font.BOLD, 10));
        JLabel reading = new JLabel(value);
        reading.setForeground(TEXT);
        reading.setFont(new Font("SansSerif", Font.BOLD, 12));
        reading.setBorder(new EmptyBorder(6, 0, 0, 0));

        card.add(label);
        card.add(reading);
        return card;
    }

    private static JPanel createModuleCard(String number, String title, String description,
                                          String actionText, Runnable action) {
        JPanel card = new JPanel();
        card.setBackground(CARD_BG);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(229, 233, 241), 1, true),
                new EmptyBorder(20, 19, 20, 19)));

        JLabel index = new JLabel(number);
        index.setForeground(ACCENT);
        index.setFont(new Font("SansSerif", Font.BOLD, 12));

        JLabel heading = new JLabel(title);
        heading.setForeground(TEXT);
        heading.setFont(new Font("SansSerif", Font.BOLD, 20));
        heading.setBorder(new EmptyBorder(18, 0, 9, 0));

        JLabel detail = new JLabel("<html><div style='width:175px'>" + description + "</div></html>");
        detail.setForeground(MUTED);
        detail.setFont(new Font("SansSerif", Font.PLAIN, 12));

        JButton button = createPrimaryButton(actionText);
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.addActionListener(e -> action.run());

        card.add(index);
        card.add(heading);
        card.add(detail);
        card.add(Box.createVerticalGlue());
        card.add(button);
        return card;
    }

    private static JPanel createFeaturePage(String titleText, String description, String status) {
        JPanel page = new JPanel(new BorderLayout());
        page.setOpaque(false);

        JPanel content = new JPanel();
        content.setBackground(CARD_BG);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(229, 233, 241), 1, true),
                new EmptyBorder(28, 30, 28, 30)));

        JLabel title = new JLabel(titleText);
        title.setForeground(TEXT);
        title.setFont(new Font("SansSerif", Font.BOLD, 23));

        JLabel descriptionLabel = new JLabel("<html><div style='width:560px'>" + description + "</div></html>");
        descriptionLabel.setForeground(MUTED);
        descriptionLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        descriptionLabel.setBorder(new EmptyBorder(12, 0, 22, 0));

        JLabel statusText = new JLabel(status);
        statusText.setForeground(new Color(151, 99, 28));
        statusText.setFont(new Font("SansSerif", Font.BOLD, 12));
        statusText.setBorder(new EmptyBorder(0, 0, 22, 0));

        JButton back = createPrimaryButton("Back to Home");
        back.setAlignmentX(Component.LEFT_ALIGNMENT);
        back.addActionListener(e -> showPage("home"));

        content.add(title);
        content.add(descriptionLabel);
        content.add(statusText);
        content.add(back);

        page.add(content, BorderLayout.NORTH);
        return page;
    }

    private static JPanel createFooter() {
        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        footer.setBorder(new EmptyBorder(15, 0, 0, 0));

        statusLabel = new JLabel("LemunAI is ready.");
        statusLabel.setForeground(MUTED);
        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 11));
        footer.add(statusLabel, BorderLayout.WEST);

        JLabel note = new JLabel("Desktop interface");
        note.setForeground(MUTED);
        note.setFont(new Font("SansSerif", Font.PLAIN, 11));
        footer.add(note, BorderLayout.EAST);
        return footer;
    }

    private static JButton createPrimaryButton(String text) {
        JButton button = new JButton(text);
        button.setForeground(Color.WHITE);
        button.setBackground(ACCENT);
        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(11, 15, 11, 15));
        button.setCursor(java.awt.Cursor.getPredefinedCursor(java.awt.Cursor.HAND_CURSOR));
        return button;
    }

    private static void showPage(String page) {
        CARD_LAYOUT.show(PAGE_CONTAINER, page);
        if (statusLabel != null) {
            String label = page.substring(0, 1).toUpperCase() + page.substring(1);
            statusLabel.setText("Opened " + label + " workspace.");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            // Keep the default Swing look and feel if the system one is unavailable.
        }

        SwingUtilities.invokeLater(() -> {
            if (CheckAuth.check()) {
                Userinterface.GUI();
            } else {
                JOptionPane.showMessageDialog(
                        null,
                        "Authentication failed.",
                        "LemunAI login",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
