package imutabl.ui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Box;
import javax.swing.JPanel;
import javax.swing.JTextField;

import imutabl.model.ImutablSystem;
import imutabl.model.Post;
import imutabl.model.User;

public class ExploreScreen extends Screen implements ActionListener {
    private JTextField searchField;
    private RoundButton searchButton;
    private RoundPanel searchCard;

    public ExploreScreen(ImutablSystem system, MainFrame frame) {
        super(system, frame, false);
        searchCard = new RoundPanel(new BorderLayout(10, 0), Theme.SURFACE, Theme.BORDER, 22);
        searchCard.setBorder(Theme.padding(14, 14, 14, 14));
        searchField = Theme.field(20);
        searchField.addActionListener(this);
        searchCard.add(searchField, BorderLayout.CENTER);
        searchButton = RoundButton.primary("Search");
        searchButton.addActionListener(this);
        searchCard.add(searchButton, BorderLayout.EAST);
    }

    public String getTitle() {
        return "Explore";
    }

    public void refresh() {
        search(searchField.getText());
    }

    private void search(String word) {
        clear();
        addMain(header("Explore", "Search people and posts on Imutabl"), 18);
        addMain(searchCard, 18);
        String text = word.trim();
        User[] users = system.searchUsers(text);
        Post[] posts = system.searchPosts(text);
        if (text.equalsIgnoreCase("")) {
            addMain(section("CREATORS"), 8);
        } else {
            addMain(section("PEOPLE  (" + users.length + ")"), 8);
        }
        RoundPanel people = card();
        people.setBorder(Theme.padding(8, 18, 8, 18));
        JPanel list = stack();
        for (int i = 0; i < users.length; i++) {
            UserRow row = new UserRow(users[i], system, frame, false);
            row.setAlignmentX(0f);
            list.add(row);
        }
        if (users.length == 0) {
            list.add(Theme.label("No people found for \"" + text + "\"", Font.PLAIN, 14, Theme.MUTED));
            list.add(Box.createRigidArea(new Dimension(0, 10)));
        }
        people.add(list, BorderLayout.CENTER);
        addMain(people, 20);

        if (text.equalsIgnoreCase("")) {
            addMain(section("TRENDING POSTS"), 8);
        } else {
            addMain(section("POSTS  (" + posts.length + ")"), 8);
        }
        int limit = posts.length;
        if (text.equalsIgnoreCase("") && limit > 3) {
            limit = 3;
        }
        for (int i = 0; i < limit; i++) {
            addMain(new PostCard(posts[i], system, frame), 12);
        }
        if (posts.length == 0) {
            RoundPanel empty = card();
            empty.add(Theme.label("No posts found for \"" + text + "\"", Font.PLAIN, 14, Theme.MUTED), BorderLayout.CENTER);
            addMain(empty, 12);
        }
        done();
    }

    public void actionPerformed(ActionEvent e) {
        search(searchField.getText());
        scrollTop();
    }
}
