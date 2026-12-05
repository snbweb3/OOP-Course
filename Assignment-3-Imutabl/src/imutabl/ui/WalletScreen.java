package imutabl.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Box;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import imutabl.exceptions.InsufficientBalanceException;
import imutabl.exceptions.InvalidActionException;
import imutabl.model.ImutablSystem;
import imutabl.model.Payable;
import imutabl.model.Trackable;
import imutabl.model.Transaction;
import imutabl.model.Wallet;

public class WalletScreen extends Screen implements ActionListener {
    private JTextField receiverField;
    private JTextField amountField;
    private RoundButton sendButton;
    private RoundButton smallButton;
    private RoundButton mediumButton;
    private RoundButton largeButton;
    private RoundPanel sendCard;

    public WalletScreen(ImutablSystem system, MainFrame frame) {
        super(system, frame, true);
        sendCard = card();
        JPanel form = stack();
        form.add(Theme.label("Send or tip ETH", Font.BOLD, 18, Theme.TEXT));
        form.add(Box.createRigidArea(new Dimension(0, 4)));
        form.add(Theme.label("Minimum " + Payable.MIN_AMOUNT + " ETH on " + Payable.NETWORK + ".", Font.PLAIN, 13, Theme.MUTED));
        form.add(Box.createRigidArea(new Dimension(0, 16)));
        form.add(Theme.label("To (username)", Font.BOLD, 13, Theme.SECONDARY));
        form.add(Box.createRigidArea(new Dimension(0, 8)));
        receiverField = Theme.field(20);
        form.add(receiverField);
        form.add(Box.createRigidArea(new Dimension(0, 14)));
        form.add(Theme.label("Amount (ETH)", Font.BOLD, 13, Theme.SECONDARY));
        form.add(Box.createRigidArea(new Dimension(0, 8)));
        amountField = Theme.field(20);
        amountField.addActionListener(this);
        form.add(amountField);
        form.add(Box.createRigidArea(new Dimension(0, 12)));
        JPanel quick = flow(0);
        smallButton = RoundButton.secondary("0.001");
        mediumButton = RoundButton.secondary("0.01");
        largeButton = RoundButton.secondary("0.05");
        smallButton.addActionListener(this);
        mediumButton.addActionListener(this);
        largeButton.addActionListener(this);
        quick.add(smallButton);
        quick.add(Box.createRigidArea(new Dimension(8, 0)));
        quick.add(mediumButton);
        quick.add(Box.createRigidArea(new Dimension(8, 0)));
        quick.add(largeButton);
        form.add(quick);
        form.add(Box.createRigidArea(new Dimension(0, 16)));
        sendButton = RoundButton.primary("Send tip");
        sendButton.setFont(Theme.font(Font.BOLD, 15));
        sendButton.setBorder(Theme.padding(11, 20, 11, 20));
        sendButton.addActionListener(this);
        form.add(sendButton);
        for (int i = 0; i < form.getComponentCount(); i++) {
            ((JComponent) form.getComponent(i)).setAlignmentX(0f);
        }
        Theme.fixWidth(receiverField, 258);
        Theme.fixWidth(amountField, 258);
        Theme.fixWidth(sendButton, 258);
        sendCard.add(form, BorderLayout.CENTER);
    }

    public String getTitle() {
        return "Wallet";
    }

    public void setReceiver(String username) {
        receiverField.setText(username);
        amountField.setText("");
    }

    public void refresh() {
        clear();
        Wallet wallet = system.getCurrentUser().getWallet();
        addMain(header("Wallet", "Your built-in wallet on " + Payable.NETWORK), 18);

        final RoundPanel balanceCard = new RoundPanel(new BorderLayout(), Theme.SURFACE, Theme.BORDER, 22) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setPaint(new GradientPaint(0, 0, new Color(60, 34, 8), getWidth(), getHeight(), new Color(6, 40, 70)));
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 22, 22);
                g2.setColor(new Color(255, 255, 255, 30));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 22, 22);
                g2.dispose();
            }
        };
        balanceCard.setBorder(Theme.padding(24, 26, 24, 26));
        JPanel balanceText = stack();
        JPanel topRow = new JPanel(new BorderLayout());
        topRow.setOpaque(false);
        topRow.setAlignmentX(0f);
        topRow.add(Theme.label("Total balance", Font.BOLD, 14, Theme.SECONDARY), BorderLayout.WEST);
        topRow.add(chip(Payable.NETWORK + " network", new Color(17, 145, 231, 60), Theme.CYAN), BorderLayout.EAST);
        balanceText.add(topRow);
        balanceText.add(Box.createRigidArea(new Dimension(0, 10)));
        balanceText.add(Theme.label(wallet.getBalance() + " ETH", Font.BOLD, 40, Theme.TEXT));
        balanceText.add(Box.createRigidArea(new Dimension(0, 4)));
        int dollars = (int) (wallet.getBalance() * 3500);
        balanceText.add(Theme.label("About $" + dollars + " USD", Font.PLAIN, 14, Theme.SECONDARY));
        balanceText.add(Box.createRigidArea(new Dimension(0, 18)));
        balanceText.add(Theme.label(wallet.getShortAddress(), Font.PLAIN, 13, Theme.MUTED));
        balanceCard.add(balanceText, BorderLayout.CENTER);
        addMain(balanceCard, 16);

        addMain(section("ACTIVITY  (up to " + Trackable.MAX_HISTORY + ")"), 8);
        RoundPanel activity = card();
        activity.setBorder(Theme.padding(8, 20, 8, 20));
        JPanel list = stack();
        Transaction[] history = wallet.getHistory();
        for (int i = 0; i < wallet.getHistoryCount(); i++) {
            JPanel row = new JPanel(new BorderLayout());
            row.setOpaque(false);
            row.setBorder(Theme.padding(10, 0, 10, 0));
            row.setAlignmentX(0f);
            JPanel left = stack();
            String title;
            JLabel amount;
            if (history[i].getType().equalsIgnoreCase(Trackable.TYPE_SENT)) {
                title = "Sent to " + history[i].getOtherName();
                amount = Theme.label("- " + Wallet.round(history[i].getAmount()) + " ETH", Font.BOLD, 14, Theme.ERROR);
            } else {
                title = "Received from " + history[i].getOtherName();
                amount = Theme.label("+ " + Wallet.round(history[i].getAmount()) + " ETH", Font.BOLD, 14, Theme.SUCCESS);
            }
            left.add(Theme.label(title, Font.BOLD, 14, Theme.TEXT));
            left.add(Theme.label(history[i].getType() + "  .  " + history[i].getTime(), Font.PLAIN, 12, Theme.MUTED));
            row.add(left, BorderLayout.WEST);
            row.add(amount, BorderLayout.EAST);
            list.add(row);
        }
        if (wallet.getHistoryCount() == 0) {
            list.add(Theme.label("No activity yet", Font.PLAIN, 14, Theme.MUTED));
        }
        activity.add(list, BorderLayout.CENTER);
        addMain(activity, 16);

        side.add(Box.createRigidArea(new Dimension(0, 66)));
        addSide(sendCard, 16);
        done();
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == smallButton) {
            amountField.setText("0.001");
        } else if (e.getSource() == mediumButton) {
            amountField.setText("0.01");
        } else if (e.getSource() == largeButton) {
            amountField.setText("0.05");
        } else {
            boolean sent = false;
            try {
                system.tip(receiverField.getText(), amountField.getText());
                sent = true;
                showInfo("Tip sent", "You sent " + amountField.getText().trim() + " ETH to @" + receiverField.getText().trim() + ".");
            } catch (NumberFormatException ex) {
                showError("Invalid amount", "\"" + amountField.getText() + "\" is not a number. Enter an amount like 0.01");
            } catch (InsufficientBalanceException ex) {
                showError("Insufficient balance", ex.getMessage());
            } catch (InvalidActionException ex) {
                showError("Cannot send", ex.getMessage());
            } catch (IllegalArgumentException ex) {
                showError("Invalid amount", ex.getMessage());
            } finally {
                frame.updateBadge();
            }
            if (sent) {
                amountField.setText("");
                refresh();
            }
        }
    }
}
