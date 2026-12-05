package imutabl.model;

import imutabl.exceptions.InsufficientBalanceException;
import imutabl.exceptions.InvalidActionException;
import imutabl.exceptions.LoginFailedException;

public class ImutablSystem {
    private User[] users = new User[20];
    private int userCount;
    private Post[] posts = new Post[100];
    private int postCount;
    private Notification[] notifications = new Notification[100];
    private int notificationCount;
    private User currentUser;
    private int nextPostId;

    public ImutablSystem() {
        userCount = 0;
        postCount = 0;
        notificationCount = 0;
        currentUser = null;
        nextPostId = 1;
        loadData();
    }

    private void loadData() {
        VerifiedUser snb = new VerifiedUser("snbpunks", "Syed Noor", "imutabl123", "Builder of Imutabl. BS Computer Science at NUML Islamabad.", "Joined Sep 2026", 1284, "Founder");
        VerifiedUser meesum = new VerifiedUser("meesum", "Meesum Ali", "meesum123", "Co-presenter. Java, UI and coffee.", "Joined Oct 2026", 742, "Creator");
        User hira = new User("hira", "Hira Khan", "hira123", "Digital artist. I post sketches every Friday.", "Joined Oct 2026", 318);
        User zain = new User("zainbuilds", "Zain Ahmed", "zain123", "Learning Solidity one bug at a time.", "Joined Nov 2026", 205);
        User fatima = new User("cryptofatima", "Fatima Noor", "fatima123", "Collector. Mostly 1/1 photography.", "Joined Nov 2026", 961);
        User numl = new VerifiedUser("numlcs", "NUML CS Society", "numl123", "Official CS Society of NUML Islamabad.", "Joined Aug 2026", 2310, "Community");

        snb.setWallet(new Wallet("Syed Noor", "0x7a3f91c2e5b8d4a6f0c1e9b2a7d3f5e8c4b19e2d", 0.4825));
        meesum.setWallet(new Wallet("Meesum Ali", "0x3c9e1a7b5d2f8e4c6a0b9d1e3f5a7c2b4d6e8f10", 0.2150));
        hira.setWallet(new Wallet("Hira Khan", "0x91b2c3d4e5f60718293a4b5c6d7e8f9012345abc", 0.0900));
        zain.setWallet(new Wallet("Zain Ahmed", "0x5e6f7a8b9c0d1e2f3a4b5c6d7e8f9a0b1c2d3e4f", 0.0400));
        fatima.setWallet(new Wallet("Fatima Noor", "0xabc1234567890def1234567890abcdef12345678", 1.2500));
        numl.setWallet(new Wallet("NUML CS Society", "0xdef0987654321abc0987654321fedcba98765432", 0.6000));

        snb.getWallet().addHistory(new Transaction("Received", "Fatima Noor", 0.05, "Yesterday"));
        snb.getWallet().addHistory(new Transaction("Sent", "Hira Khan", 0.0125, "3h"));
        snb.getWallet().addHistory(new Transaction("Received", "Meesum Ali", 0.01, "1h"));
        meesum.getWallet().addHistory(new Transaction("Sent", "Syed Noor", 0.01, "1h"));

        addUser(snb);
        addUser(meesum);
        addUser(hira);
        addUser(zain);
        addUser(fatima);
        addUser(numl);

        addSamplePost(new TextPost(nextPostId++, numl, "Final project demos start next week. Bring your laptops and a working build.", "5h", 88, 14));
        addSamplePost(new ImagePost(nextPostId++, fatima, "Golden hour over Margalla Hills. Minted as a 1/1.", "3h", 214, 31, "Margalla Sunset"));
        addSamplePost(new TextPost(nextPostId++, zain, "Spent four hours on a bug. It was a missing semicolon. Again.", "2h", 57, 6));
        addSamplePost(new ImagePost(nextPostId++, hira, "Friday sketch drop. Ink on paper, scanned and posted here first.", "1h", 132, 19, "Ink Study 07"));
        addSamplePost(new TextPost(nextPostId++, meesum, "Every post you make on Imutabl is yours to keep. Post, collect, keep.", "40m", 96, 12));
        addSamplePost(new TextPost(nextPostId++, snb, "Imutabl desktop is live for our OOP project. Built fully in Java Swing.", "12m", 143, 27));

        addNotification("like", "Fatima Noor liked your post", "8m");
        addNotification("follow", "Hira Khan started following you", "25m");
        addNotification("tip", "Meesum Ali tipped you 0.01 ETH", "1h");
        addNotification("like", "Zain Ahmed liked your post", "2h");
        addNotification("share", "NUML CS Society shared your post", "4h");
        notifications[3].setRead(true);
        notifications[4].setRead(true);
    }

    private void addUser(User user) {
        if (userCount < users.length) {
            users[userCount] = user;
            userCount++;
        }
    }

    private void addSamplePost(Post post) {
        post.getAuthor().setPostCount(post.getAuthor().getPostCount() + 1);
        addPost(post);
    }

    private void addPost(Post post) {
        if (postCount < posts.length) {
            for (int i = postCount; i > 0; i--) {
                posts[i] = posts[i - 1];
            }
            posts[0] = post;
            postCount++;
        }
    }

    public void addNotification(String type, String message, String time) {
        if (notificationCount < notifications.length) {
            for (int i = notificationCount; i > 0; i--) {
                notifications[i] = notifications[i - 1];
            }
            notifications[0] = new Notification(type, message, time);
            notificationCount++;
        }
    }

    public User login(String username, String password) throws LoginFailedException {
        if (username == null || username.trim().equalsIgnoreCase("") || password == null || password.equalsIgnoreCase("")) {
            throw new IllegalArgumentException("Enter both username and password.");
        }
        User user = findUser(username.trim());
        if (user == null) {
            throw new LoginFailedException(username, "No account found for @" + username.trim() + ".");
        } else if (!user.checkPassword(password)) {
            throw new LoginFailedException(username, "Wrong password for @" + user.getUsername() + ". Please try again.");
        } else if (user.isBlocked()) {
            throw new LoginFailedException(username, "@" + user.getUsername() + " is blocked.");
        } else {
            currentUser = user;
            return user;
        }
    }

    public void logout() {
        currentUser = null;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public User findUser(String username) {
        String name = username;
        if (name.startsWith("@")) {
            name = name.substring(1);
        }
        for (int i = 0; i < userCount; i++) {
            if (users[i].getUsername().equalsIgnoreCase(name)) {
                return users[i];
            }
        }
        return null;
    }

    public Post publish(String text, String imageName) throws InvalidActionException {
        Post post;
        if (imageName == null || imageName.trim().equalsIgnoreCase("")) {
            post = currentUser.createPost(nextPostId, text);
        } else {
            post = currentUser.createPost(nextPostId, text, imageName.trim());
        }
        nextPostId++;
        addPost(post);
        return post;
    }

    public void likePost(Post post) {
        if (post.isLiked()) {
            post.unlike();
        } else {
            post.like();
        }
    }

    public void sharePost(Post post) {
        post.share();
        if (post.getAuthor() != currentUser) {
            addNotification("share", "You shared a post by " + post.getAuthor().getDisplayName(), "now");
        }
    }

    public void reportPost(Post post, String reason) throws InvalidActionException {
        if (post.getAuthor() == currentUser) {
            throw new InvalidActionException("You cannot report your own post.");
        }
        post.report(reason);
        addNotification("report", "Thanks. Your report on post #" + post.getId() + " was sent (" + post.getReports() + " of " + Reportable.MAX_REPORTS + ")", "now");
    }

    public void followUser(User other) throws InvalidActionException {
        if (currentUser.isFollowing(other)) {
            currentUser.unfollow(other);
        } else {
            currentUser.follow(other);
            addNotification("follow", "You followed " + other.getDisplayName(), "now");
        }
    }

    public void tip(String username, String amountText) throws InsufficientBalanceException, InvalidActionException {
        double amount = Double.parseDouble(amountText.trim());
        User receiver = findUser(username.trim());
        if (receiver == null) {
            throw new InvalidActionException("No account found for " + username.trim() + ".");
        } else if (receiver == currentUser) {
            throw new InvalidActionException("You cannot tip yourself.");
        }
        currentUser.getWallet().tip(receiver.getWallet(), amount);
        addNotification("tip", "You tipped " + receiver.getDisplayName() + " " + Wallet.round(amount) + " ETH", "now");
    }

    public Post[] getPosts() {
        Post[] list = new Post[postCount];
        for (int i = 0; i < postCount; i++) {
            list[i] = posts[i];
        }
        return list;
    }

    public Post[] getPostsBy(Account account) {
        int count = 0;
        for (int i = 0; i < postCount; i++) {
            if (posts[i].getAuthor() == account) {
                count++;
            }
        }
        Post[] list = new Post[count];
        int index = 0;
        for (int i = 0; i < postCount; i++) {
            if (posts[i].getAuthor() == account) {
                list[index] = posts[i];
                index++;
            }
        }
        return list;
    }

    public Post[] searchPosts(String word) {
        int count = 0;
        for (int i = 0; i < postCount; i++) {
            if (posts[i].contains(word)) {
                count++;
            }
        }
        Post[] list = new Post[count];
        int index = 0;
        for (int i = 0; i < postCount; i++) {
            if (posts[i].contains(word)) {
                list[index] = posts[i];
                index++;
            }
        }
        return list;
    }

    public User[] searchUsers(String word) {
        String text = word.toLowerCase();
        int count = 0;
        for (int i = 0; i < userCount; i++) {
            if (users[i].getUsername().toLowerCase().contains(text) || users[i].getDisplayName().toLowerCase().contains(text)) {
                count++;
            }
        }
        User[] list = new User[count];
        int index = 0;
        for (int i = 0; i < userCount; i++) {
            if (users[i].getUsername().toLowerCase().contains(text) || users[i].getDisplayName().toLowerCase().contains(text)) {
                list[index] = users[i];
                index++;
            }
        }
        return list;
    }

    public User[] getSuggestions() {
        int count = 0;
        for (int i = 0; i < userCount; i++) {
            if (users[i] != currentUser && !currentUser.isFollowing(users[i])) {
                count++;
            }
        }
        if (count > 3) {
            count = 3;
        }
        User[] list = new User[count];
        int index = 0;
        for (int i = 0; i < userCount && index < count; i++) {
            if (users[i] != currentUser && !currentUser.isFollowing(users[i])) {
                list[index] = users[i];
                index++;
            }
        }
        return list;
    }

    public User[] getUsers() {
        User[] list = new User[userCount];
        for (int i = 0; i < userCount; i++) {
            list[i] = users[i];
        }
        return list;
    }

    public Notification[] getNotifications() {
        Notification[] list = new Notification[notificationCount];
        for (int i = 0; i < notificationCount; i++) {
            list[i] = notifications[i];
        }
        return list;
    }

    public int getUnreadCount() {
        int count = 0;
        for (int i = 0; i < notificationCount; i++) {
            if (!notifications[i].isRead()) {
                count++;
            }
        }
        return count;
    }

    public void markAllRead() {
        for (int i = 0; i < notificationCount; i++) {
            notifications[i].setRead(true);
        }
    }
}
