package imutabl.ui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;

import imutabl.model.ImutablSystem;
import imutabl.model.User;

public class MainFrame extends JFrame {
    private ImutablSystem system;
    private CardLayout rootLayout;
    private JPanel root;
    private LoginScreen loginScreen;
    private Sidebar sidebar;
    private CardLayout contentLayout;
    private JPanel content;
    private Screen[] screens = new Screen[7];
    private String currentName = "Home";
    private ProfileScreen profileScreen;
    private WalletScreen walletScreen;

    public MainFrame(ImutablSystem system) {
        super("Imutabl | Post, collect, keep");
        this.system = system;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1280, 820);
        setMinimumSize(new Dimension(1100, 700));
        setLocationRelativeTo(null);
        ImageIcon icon = Theme.logo(64);
        if (icon != null) {
            setIconImage(icon.getImage());
        }

        rootLayout = new CardLayout();
        root = new JPanel(rootLayout);
        root.setBackground(Theme.BACKGROUND);

        loginScreen = new LoginScreen(system, this);
        root.add(loginScreen, "login");

        JPanel appPanel = new JPanel(new BorderLayout());
        appPanel.setBackground(Theme.BACKGROUND);
        sidebar = new Sidebar(system, this);
        appPanel.add(sidebar, BorderLayout.WEST);

        contentLayout = new CardLayout();
        content = new JPanel(contentLayout);
        content.setBackground(Theme.BACKGROUND);
        profileScreen = new ProfileScreen(system, this);
        walletScreen = new WalletScreen(system, this);
        screens[0] = new FeedScreen(system, this);
        screens[1] = new ExploreScreen(system, this);
        screens[2] = new NotificationsScreen(system, this);
        screens[3] = walletScreen;
        screens[4] = profileScreen;
        screens[5] = new ComposeScreen(system, this);
        screens[6] = new OffersScreen(system, this);
        for (int i = 0; i < screens.length; i++) {
            content.add(screens[i], screens[i].getTitle());
        }
        appPanel.add(content, BorderLayout.CENTER);
        root.add(appPanel, "app");

        setContentPane(root);
        rootLayout.show(root, "login");
    }

    public ImutablSystem getSystem() {
        return system;
    }

    public void openApp() {
        sidebar.updateUser();
        rootLayout.show(root, "app");
        showScreen("Home");
    }

    public void logout() {
        system.logout();
        loginScreen.reset();
        rootLayout.show(root, "login");
    }

    public void showScreen(String name) {
        for (int i = 0; i < screens.length; i++) {
            if (screens[i].getTitle().equalsIgnoreCase(name)) {
                screens[i].refresh();
                contentLayout.show(content, screens[i].getTitle());
            }
        }
        currentName = name;
        sidebar.setActive(name);
        updateBadge();
    }

    public void refreshScreen() {
        for (int i = 0; i < screens.length; i++) {
            if (screens[i].getTitle().equalsIgnoreCase(currentName)) {
                screens[i].refresh();
            }
        }
        updateBadge();
    }

    public void showProfile(User user) {
        profileScreen.setUser(user);
        showScreen("Profile");
        if (user != system.getCurrentUser()) {
            sidebar.setActive("");
        }
    }

    public void openTip(String username) {
        walletScreen.setReceiver(username);
        showScreen("Wallet");
    }

    public void updateBadge() {
        sidebar.setBadge(system.getUnreadCount());
        sidebar.setOffersBadge(system.getPendingOfferCount());
    }
}
