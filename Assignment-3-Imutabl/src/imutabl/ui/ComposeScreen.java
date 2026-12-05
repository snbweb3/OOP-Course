package imutabl.ui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import imutabl.exceptions.InvalidActionException;
import imutabl.model.ImutablSystem;
import imutabl.model.Postable;

public class ComposeScreen extends Screen implements ActionListener {
    private JTextArea textArea;
    private JLabel counterLabel;
    private JCheckBox imageBox;
    private JTextField imageField;
    private RoundButton postButton;
    private RoundButton clearButton;
    private JPanel avatarHolder;

    public ComposeScreen(ImutablSystem system, MainFrame frame) {
        super(system, frame, true);
        addMain(header("Compose", "Share something with your collectors"), 18);

        RoundPanel editor = new RoundPanel(new BorderLayout(14, 0), Theme.SURFACE, Theme.BORDER, 22);
        editor.setBorder(Theme.padding(20, 20, 18, 20));
        avatarHolder = new JPanel(new BorderLayout());
        avatarHolder.setOpaque(false);
        editor.add(avatarHolder, BorderLayout.WEST);

        JPanel body = stack();
        textArea = new JTextArea(7, 30);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setBackground(Theme.RAISED);
        textArea.setForeground(Theme.TEXT);
        textArea.setCaretColor(Theme.ORANGE);
        textArea.setSelectionColor(Theme.BLUE);
        textArea.setFont(Theme.font(Font.PLAIN, 16));
        textArea.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Theme.STRONG, 1), Theme.padding(14, 14, 14, 14)));
        textArea.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                updateCounter();
            }

            public void removeUpdate(DocumentEvent e) {
                updateCounter();
            }

            public void changedUpdate(DocumentEvent e) {
                updateCounter();
            }
        });
        textArea.setAlignmentX(0f);
        body.add(textArea);
        body.add(Box.createRigidArea(new Dimension(0, 14)));

        JPanel imageRow = new JPanel(new BorderLayout(12, 0));
        imageRow.setOpaque(false);
        imageRow.setAlignmentX(0f);
        imageBox = new JCheckBox("Add an image");
        imageBox.setOpaque(false);
        imageBox.setForeground(Theme.SECONDARY);
        imageBox.setFont(Theme.font(Font.PLAIN, 14));
        imageBox.setFocusPainted(false);
        imageBox.addActionListener(this);
        imageRow.add(imageBox, BorderLayout.WEST);
        imageField = Theme.field(16);
        imageField.setText("Image title");
        imageField.setEnabled(false);
        imageField.setDisabledTextColor(Theme.MUTED);
        imageRow.add(imageField, BorderLayout.CENTER);
        body.add(imageRow);
        body.add(Box.createRigidArea(new Dimension(0, 16)));

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);
        bottom.setAlignmentX(0f);
        counterLabel = Theme.label("0 / " + Postable.MAX_POST_LENGTH, Font.BOLD, 13, Theme.MUTED);
        bottom.add(counterLabel, BorderLayout.WEST);
        JPanel buttons = flow(8);
        clearButton = RoundButton.secondary("Clear");
        clearButton.addActionListener(this);
        postButton = RoundButton.primary("Post");
        postButton.setBorder(Theme.padding(9, 26, 9, 26));
        postButton.addActionListener(this);
        buttons.add(clearButton);
        buttons.add(postButton);
        bottom.add(buttons, BorderLayout.EAST);
        body.add(bottom);
        editor.add(body, BorderLayout.CENTER);
        addMain(editor, 16);

        side.add(Box.createRigidArea(new Dimension(0, 66)));
        RoundPanel rules = card();
        JPanel rulesText = stack();
        rulesText.add(Theme.label("Posting rules", Font.BOLD, 16, Theme.TEXT));
        rulesText.add(Box.createRigidArea(new Dimension(0, 10)));
        rulesText.add(Theme.label("A post cannot be empty.", Font.PLAIN, 13, Theme.SECONDARY));
        rulesText.add(Box.createRigidArea(new Dimension(0, 6)));
        rulesText.add(Theme.label("Maximum " + Postable.MAX_POST_LENGTH + " characters.", Font.PLAIN, 13, Theme.SECONDARY));
        rulesText.add(Box.createRigidArea(new Dimension(0, 6)));
        rulesText.add(Theme.label("Image posts are minted as a 1/1.", Font.PLAIN, 13, Theme.SECONDARY));
        rulesText.add(Box.createRigidArea(new Dimension(0, 6)));
        rulesText.add(Theme.label("A member can post up to 20 times.", Font.PLAIN, 13, Theme.SECONDARY));
        rulesText.add(Box.createRigidArea(new Dimension(0, 6)));
        rulesText.add(Theme.label("Verified accounts can post 50 times.", Font.PLAIN, 13, Theme.SECONDARY));
        rules.add(rulesText, BorderLayout.CENTER);
        addSide(rules, 16);
    }

    public String getTitle() {
        return "Compose";
    }

    public void refresh() {
        avatarHolder.removeAll();
        avatarHolder.add(new Avatar(system.getCurrentUser(), 42), BorderLayout.NORTH);
        avatarHolder.revalidate();
        updateCounter();
    }

    private void updateCounter() {
        int length = textArea.getText().trim().length();
        counterLabel.setText(length + " / " + Postable.MAX_POST_LENGTH);
        if (length > Postable.MAX_POST_LENGTH) {
            counterLabel.setForeground(Theme.ERROR);
        } else if (length > Postable.MAX_POST_LENGTH - 30) {
            counterLabel.setForeground(Theme.ORANGE);
        } else {
            counterLabel.setForeground(Theme.MUTED);
        }
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == imageBox) {
            imageField.setEnabled(imageBox.isSelected());
            if (imageBox.isSelected() && imageField.getText().equalsIgnoreCase("Image title")) {
                imageField.setText("");
                imageField.requestFocus();
            }
        } else if (e.getSource() == clearButton) {
            textArea.setText("");
        } else if (e.getSource() == postButton) {
            String imageName = "";
            if (imageBox.isSelected()) {
                imageName = imageField.getText();
            }
            boolean posted = false;
            try {
                system.publish(textArea.getText(), imageName);
                posted = true;
                showInfo("Posted", "Your post is live on Imutabl.");
            } catch (InvalidActionException ex) {
                showError("Cannot post", ex.getMessage());
            } finally {
                updateCounter();
            }
            if (posted) {
                textArea.setText("");
                imageBox.setSelected(false);
                imageField.setText("Image title");
                imageField.setEnabled(false);
                frame.showScreen("Home");
            }
        }
    }
}
