package imutabl.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BoxLayout;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import imutabl.exceptions.InsufficientBalanceException;
import imutabl.exceptions.InvalidActionException;
import imutabl.model.ImutablSystem;
import imutabl.model.Offer;
import imutabl.model.Tradable;
import imutabl.model.Wallet;

public class OfferRow extends RoundPanel implements ActionListener {
    private Offer offer;
    private ImutablSystem system;
    private MainFrame frame;
    private RoundButton acceptButton;
    private RoundButton declineButton;

    public OfferRow(Offer offer, ImutablSystem system, MainFrame frame, boolean incoming) {
        super(new BorderLayout(14, 0), Theme.SURFACE, Theme.BORDER, 20);
        this.offer = offer;
        this.system = system;
        this.frame = frame;
        setBorder(Theme.padding(14, 16, 14, 16));

        if (incoming) {
            add(new Avatar(offer.getBuyer(), 42), BorderLayout.WEST);
        } else {
            add(new Avatar(offer.getSeller(), 42), BorderLayout.WEST);
        }

        JPanel text = new JPanel();
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));
        text.setOpaque(false);
        String title;
        if (incoming) {
            title = offer.getBuyer().getDisplayName() + " offered " + Wallet.round(offer.getAmount()) + " ETH";
        } else {
            title = "You offered " + Wallet.round(offer.getAmount()) + " ETH to " + offer.getSeller().getDisplayName();
        }
        text.add(Theme.label(title, Font.BOLD, 15, Theme.TEXT));
        String summary = offer.getPost().getText();
        if (summary.length() > 30) {
            summary = summary.substring(0, 30) + "...";
        }
        JPanel info = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        info.setOpaque(false);
        info.setAlignmentX(0f);
        info.add(Theme.label("Post #" + offer.getPost().getId() + "  .  " + summary + "  .  " + offer.getTime(), Font.PLAIN, 12, Theme.MUTED));
        info.setBorder(Theme.padding(3, 0, 0, 0));
        text.add(info);
        add(text, BorderLayout.CENTER);

        JPanel right = new JPanel(new GridBagLayout());
        right.setOpaque(false);
        if (offer.isPending() && incoming) {
            JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
            buttons.setOpaque(false);
            acceptButton = RoundButton.primary("Accept");
            declineButton = RoundButton.secondary("Decline");
            acceptButton.addActionListener(this);
            declineButton.addActionListener(this);
            buttons.add(declineButton);
            buttons.add(acceptButton);
            right.add(buttons);
        } else {
            Color fill = Theme.RAISED;
            Color textColor = Theme.MUTED;
            if (offer.getStatus().equalsIgnoreCase(Tradable.OFFER_ACCEPTED)) {
                fill = new Color(14, 50, 30);
                textColor = Theme.SUCCESS;
            } else if (offer.getStatus().equalsIgnoreCase(Tradable.OFFER_DECLINED)) {
                fill = new Color(60, 20, 20);
                textColor = Theme.ERROR;
            } else {
                fill = Theme.SOFT;
                textColor = Theme.ORANGE;
            }
            right.add(Screen.chip(offer.getStatus(), fill, textColor));
        }
        add(right, BorderLayout.EAST);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == acceptButton) {
            try {
                system.acceptOffer(offer);
                JOptionPane.showMessageDialog(frame, "Offer accepted. " + Wallet.round(offer.getAmount()) + " ETH was added to your balance and post #" + offer.getPost().getId() + " now belongs to " + offer.getBuyer().getDisplayName() + ".", "Offer accepted", JOptionPane.INFORMATION_MESSAGE);
            } catch (InsufficientBalanceException ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage(), "Insufficient balance", JOptionPane.ERROR_MESSAGE);
            } catch (InvalidActionException ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage(), "Cannot accept", JOptionPane.ERROR_MESSAGE);
            } finally {
                frame.refreshScreen();
            }
        } else if (e.getSource() == declineButton) {
            try {
                system.declineOffer(offer);
            } catch (InvalidActionException ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage(), "Cannot decline", JOptionPane.ERROR_MESSAGE);
            } finally {
                frame.refreshScreen();
            }
        }
    }
}
