package imutabl.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagLayout;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JComponent;
import javax.swing.JPanel;

import imutabl.model.ImutablSystem;
import imutabl.model.Notification;

public class NotificationsScreen extends Screen implements ActionListener {
    private RoundButton readButton;

    public NotificationsScreen(ImutablSystem system, MainFrame frame) {
        super(system, frame, false);
        readButton = RoundButton.secondary("Mark all as read");
        readButton.addActionListener(this);
    }

    public String getTitle() {
        return "Notifications";
    }

    private Color getColor(String type) {
        if (type.equalsIgnoreCase("like")) {
            return new Color(236, 72, 153);
        } else if (type.equalsIgnoreCase("follow")) {
            return Theme.BLUE;
        } else if (type.equalsIgnoreCase("tip")) {
            return Theme.ORANGE;
        } else if (type.equalsIgnoreCase("reply")) {
            return Theme.CYAN;
        } else if (type.equalsIgnoreCase("offer")) {
            return new Color(139, 92, 246);
        } else if (type.equalsIgnoreCase("accepted")) {
            return Theme.SUCCESS;
        } else if (type.equalsIgnoreCase("collect")) {
            return Theme.ORANGE;
        } else if (type.equalsIgnoreCase("sale")) {
            return Theme.BLUE;
        } else if (type.equalsIgnoreCase("report")) {
            return Theme.ERROR;
        } else {
            return Theme.CYAN;
        }
    }

    private String getTag(String type) {
        if (type.equalsIgnoreCase("like")) {
            return "Like";
        } else if (type.equalsIgnoreCase("follow")) {
            return "Follow";
        } else if (type.equalsIgnoreCase("tip")) {
            return "Tip";
        } else if (type.equalsIgnoreCase("reply")) {
            return "Reply";
        } else if (type.equalsIgnoreCase("offer")) {
            return "Offer";
        } else if (type.equalsIgnoreCase("accepted")) {
            return "Offer accepted";
        } else if (type.equalsIgnoreCase("collect")) {
            return "Collected";
        } else if (type.equalsIgnoreCase("sale")) {
            return "For sale";
        } else if (type.equalsIgnoreCase("report")) {
            return "Report";
        } else {
            return "Share";
        }
    }

    public void refresh() {
        clear();
        JPanel top = header("Notifications", system.getUnreadCount() + " unread");
        JPanel holder = new JPanel(new BorderLayout());
        holder.setOpaque(false);
        holder.add(readButton, BorderLayout.SOUTH);
        top.add(holder, BorderLayout.EAST);
        addMain(top, 18);

        Notification[] list = system.getNotifications();
        for (int i = 0; i < list.length; i++) {
            final Color color = getColor(list[i].getType());
            Color fill = Theme.SURFACE;
            if (!list[i].isRead()) {
                fill = Theme.RAISED;
            }
            RoundPanel row = new RoundPanel(new BorderLayout(14, 0), fill, Theme.BORDER, 18);
            row.setBorder(Theme.padding(14, 16, 14, 16));
            JComponent dot = new JComponent() {
                protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 45));
                    g2.fillOval(0, 0, 36, 36);
                    g2.setColor(color);
                    g2.fillOval(12, 12, 12, 12);
                    g2.dispose();
                }
            };
            dot.setPreferredSize(new Dimension(36, 36));
            row.add(dot, BorderLayout.WEST);
            JPanel text = stack();
            text.add(Theme.label(list[i].getMessage(), Font.BOLD, 14, Theme.TEXT));
            text.add(Theme.label(getTag(list[i].getType()) + "  .  " + list[i].getTime(), Font.PLAIN, 12, Theme.MUTED));
            row.add(text, BorderLayout.CENTER);
            if (!list[i].isRead()) {
                JPanel right = new JPanel(new GridBagLayout());
                right.setOpaque(false);
                right.add(chip("New", Theme.SOFT, Theme.ORANGE));
                row.add(right, BorderLayout.EAST);
            }
            addMain(row, 10);
        }
        done();
    }

    public void actionPerformed(ActionEvent e) {
        system.markAllRead();
        frame.updateBadge();
        refresh();
    }
}
