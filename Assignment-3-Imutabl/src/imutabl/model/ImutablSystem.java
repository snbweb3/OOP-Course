package imutabl.model;

import imutabl.exceptions.InsufficientBalanceException;
import imutabl.exceptions.InvalidActionException;
import imutabl.exceptions.LoginFailedException;

public class ImutablSystem {
    private User[] users = new User[20];
    private int userCount;
    private Post[] posts = new Post[100];
    private int postCount;
    private Notification[] notifications = new Notification[200];
    private int notificationCount;
    private Offer[] offers = new Offer[Tradable.MAX_OFFERS];
    private int offerCount;
    private User currentUser;
    private int nextPostId;

    public ImutablSystem() {
        userCount = 0;
        postCount = 0;
        notificationCount = 0;
        offerCount = 0;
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

        snb.getWallet().addHistory(new Transaction(Trackable.TYPE_RECEIVED, "Zain Ahmed", 0.04, "2d"));
        snb.getWallet().addHistory(new Transaction(Trackable.TYPE_SENT, "Hira Khan", 0.0125, "2d"));
        snb.getWallet().addHistory(new Transaction(Trackable.TYPE_RECEIVED, "Fatima Noor", 0.05, "Yesterday"));
        snb.getWallet().addHistory(new Transaction(Trackable.TYPE_RECEIVED, "Meesum Ali", 0.01, "1h"));
        meesum.getWallet().addHistory(new Transaction(Trackable.TYPE_SENT, "Syed Noor", 0.01, "1h"));
        zain.getWallet().addHistory(new Transaction(Trackable.TYPE_SENT, "Syed Noor", 0.04, "2d"));
        hira.getWallet().addHistory(new Transaction(Trackable.TYPE_RECEIVED, "Syed Noor", 0.0125, "2d"));

        addUser(snb);
        addUser(meesum);
        addUser(hira);
        addUser(zain);
        addUser(fatima);
        addUser(numl);

        Post firstPost = new TextPost(nextPostId++, snb, "First post on Imutabl. Hello world from Java.", "3d", 52, 5);
        firstPost.setOwner(zain);
        addSamplePost(firstPost);
        Post penStudy = new ImagePost(nextPostId++, hira, "Sketch 06. Pen and wash, the first one I ever sold.", "2d", 77, 4, "Pen Study 06");
        penStudy.setOwner(snb);
        addSamplePost(penStudy);
        addSamplePost(new TextPost(nextPostId++, numl, "Final project demos start next week. Bring your laptops and a working build.", "5h", 88, 14));
        Post poster = new ImagePost(nextPostId++, numl, "Convocation poster, signed 1/1 by the CS Society.", "4h", 41, 9, "Poster 1/1");
        addSamplePost(poster);
        Post sunset = new ImagePost(nextPostId++, fatima, "Golden hour over Margalla Hills. Minted as a 1/1.", "3h", 214, 31, "Margalla Sunset");
        addSamplePost(sunset);
        addSamplePost(new TextPost(nextPostId++, zain, "Spent four hours on a bug. It was a missing semicolon. Again.", "2h", 57, 6));
        Post sketch = new ImagePost(nextPostId++, hira, "Friday sketch drop. Ink on paper, scanned and posted here first.", "1h", 132, 19, "Ink Study 07");
        addSamplePost(sketch);
        Post buildNight = new ImagePost(nextPostId++, snb, "Late night build of the Imutabl wallet screen. Dark theme, orange accents.", "50m", 61, 8, "Build Night");
        addSamplePost(buildNight);
        addSamplePost(new TextPost(nextPostId++, meesum, "Every post you make on Imutabl is yours to keep. Post, collect, keep.", "40m", 96, 12));
        Post desktop = new TextPost(nextPostId++, snb, "Imutabl desktop is live for our OOP project. Built fully in Java Swing.", "12m", 143, 27);
        addSamplePost(desktop);

        seedSale(poster, 2.5);
        seedSale(sunset, 0.05);
        seedSale(sketch, 0.02);
        seedReply(desktop, hira, "Looks super clean. Love the dark theme.");
        seedReply(desktop, zain, "Does it run in Eclipse without extra setup?");

        addOffer(new Offer(penStudy, snb, hira, 0.0125, "2d"));
        offers[0].setStatus(Tradable.OFFER_ACCEPTED);
        addOffer(new Offer(desktop, fatima, snb, 0.08, "15m"));
        addOffer(new Offer(buildNight, meesum, snb, 0.03, "10m"));

        addNotification(snb, "collect", "Zain Ahmed collected your post #1 for 0.04 ETH", "2d");
        addNotification(snb, "accepted", "Hira Khan accepted your offer of 0.0125 ETH for post #2", "2d");
        addNotification(snb, "share", "NUML CS Society shared your post", "4h");
        addNotification(snb, "like", "Zain Ahmed liked your post", "2h");
        addNotification(snb, "tip", "Meesum Ali tipped you 0.01 ETH", "1h");
        addNotification(snb, "follow", "Hira Khan started following you", "25m");
        addNotification(snb, "offer", "Fatima Noor offered 0.08 ETH for your post #10", "15m");
        addNotification(snb, "offer", "Meesum Ali offered 0.03 ETH for your post #8", "10m");
        addNotification(snb, "like", "Fatima Noor liked your post", "8m");
        addNotification(snb, "reply", "Hira Khan replied to your post: Looks super clean. Love the dark...", "5m");
        for (int i = 5; i < 10; i++) {
            notifications[i].setRead(true);
        }
    }

    private void seedSale(Post post, double price) {
        try {
            post.putOnSale(price);
        } catch (InvalidActionException e) {
            System.out.println(e.getMessage());
        }
    }

    private void seedReply(Post post, Account author, String text) {
        try {
            post.addReply(new Reply(author, text, "5m"));
        } catch (InvalidActionException e) {
            System.out.println(e.getMessage());
        }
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

    private void addOffer(Offer offer) {
        if (offerCount < offers.length) {
            offers[offerCount] = offer;
            offerCount++;
        }
    }

    public void addNotification(Account recipient, String type, String message, String time) {
        if (notificationCount < notifications.length) {
            for (int i = notificationCount; i > 0; i--) {
                notifications[i] = notifications[i - 1];
            }
            notifications[0] = new Notification(recipient, type, message, time);
            notificationCount++;
        }
    }

    private String shorten(String text) {
        if (text.length() > 40) {
            return text.substring(0, 40) + "...";
        } else {
            return text;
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
        User liker = findUser("cryptofatima");
        User replier = findUser("hira");
        post.receiveLike();
        addNotification(currentUser, "like", liker.getDisplayName() + " liked your post", "now");
        post.addReply(new Reply(replier, "Nice post! Congrats.", "now"));
        addNotification(currentUser, "reply", replier.getDisplayName() + " replied to your post: Nice post! Congrats.", "now");
        return post;
    }

    public void likePost(Post post) {
        if (post.isLiked()) {
            post.unlike();
        } else {
            post.like();
            if (post.getAuthor() != currentUser) {
                addNotification(post.getAuthor(), "like", currentUser.getDisplayName() + " liked your post", "now");
            }
        }
    }

    public void sharePost(Post post) {
        post.share();
        if (post.getAuthor() != currentUser) {
            addNotification(post.getAuthor(), "share", currentUser.getDisplayName() + " shared your post", "now");
        }
    }

    public void replyToPost(Post post, String text) throws InvalidActionException {
        String reply = "";
        if (text != null) {
            reply = text.trim();
        }
        post.addReply(new Reply(currentUser, reply, "now"));
        if (post.getAuthor() != currentUser) {
            addNotification(post.getAuthor(), "reply", currentUser.getDisplayName() + " replied to your post: " + shorten(reply), "now");
        }
    }

    public void reportPost(Post post, String reason) throws InvalidActionException {
        if (post.getAuthor() == currentUser) {
            throw new InvalidActionException("You cannot report your own post.");
        }
        post.report(reason);
        addNotification(currentUser, "report", "Thanks. Your report on post #" + post.getId() + " was sent (" + post.getReports() + " of " + Reportable.MAX_REPORTS + ")", "now");
    }

    public void followUser(User other) throws InvalidActionException {
        if (currentUser.isFollowing(other)) {
            currentUser.unfollow(other);
        } else {
            currentUser.follow(other);
            addNotification(other, "follow", currentUser.getDisplayName() + " started following you", "now");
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
        addNotification(currentUser, "tip", "You tipped " + receiver.getDisplayName() + " " + Wallet.round(amount) + " ETH", "now");
        addNotification(receiver, "tip", currentUser.getDisplayName() + " tipped you " + Wallet.round(amount) + " ETH", "now");
    }

    public void listPost(Post post, String priceText) throws InvalidActionException {
        double price = Double.parseDouble(priceText.trim());
        if (post.getOwner() != currentUser) {
            throw new InvalidActionException("Only the owner can sell this post.");
        } else if (post.isForSale()) {
            throw new InvalidActionException("This post is already for sale.");
        }
        post.putOnSale(price);
        addNotification(currentUser, "sale", "Your post #" + post.getId() + " is now for sale for " + Wallet.round(price) + " ETH", "now");
    }

    public void collectPost(Post post) throws InsufficientBalanceException, InvalidActionException {
        if (post.getOwner() == currentUser && post.getAuthor() == currentUser) {
            throw new InvalidActionException("You cannot collect your own post.");
        } else if (post.getOwner() == currentUser) {
            throw new InvalidActionException("You already collected this post.");
        } else if (!post.isForSale()) {
            throw new InvalidActionException("This post is not for sale.");
        }
        Account seller = post.getOwner();
        double price = post.getPrice();
        currentUser.getWallet().send(seller.getWallet(), price);
        post.setOwner(currentUser);
        post.takeOffSale();
        closeOffers(post, null);
        addNotification(currentUser, "collect", "You collected post #" + post.getId() + " from " + seller.getDisplayName() + " for " + Wallet.round(price) + " ETH", "now");
        addNotification(seller, "collect", currentUser.getDisplayName() + " collected your post #" + post.getId() + " for " + Wallet.round(price) + " ETH", "now");
    }

    public void makeOffer(Post post, String amountText) throws InsufficientBalanceException, InvalidActionException {
        double amount = Double.parseDouble(amountText.trim());
        if (post.getOwner() == currentUser) {
            throw new InvalidActionException("You cannot make an offer on your own post.");
        } else if (hasPendingOffer(post, currentUser)) {
            throw new InvalidActionException("You already have a pending offer on this post.");
        } else if (offerCount >= offers.length) {
            throw new InvalidActionException("Too many offers right now. Try again later.");
        } else if (amount < Tradable.MIN_PRICE) {
            throw new IllegalArgumentException("Offer must be at least " + Tradable.MIN_PRICE + " ETH.");
        } else if (amount > currentUser.getWallet().getBalance()) {
            throw new InsufficientBalanceException(Wallet.round(amount), Wallet.round(currentUser.getWallet().getBalance()));
        }
        Account seller = post.getOwner();
        addOffer(new Offer(post, currentUser, seller, amount, "now"));
        addNotification(currentUser, "offer", "Your offer of " + Wallet.round(amount) + " ETH was sent to " + seller.getDisplayName(), "now");
        addNotification(seller, "offer", currentUser.getDisplayName() + " offered " + Wallet.round(amount) + " ETH for your post #" + post.getId(), "now");
    }

    public void acceptOffer(Offer offer) throws InsufficientBalanceException, InvalidActionException {
        Post post = offer.getPost();
        Account buyer = offer.getBuyer();
        if (!offer.isPending()) {
            throw new InvalidActionException("This offer is already " + offer.getStatus().toLowerCase() + ".");
        } else if (post.getOwner() != currentUser) {
            throw new InvalidActionException("You no longer own this post.");
        } else if (buyer.getWallet().getBalance() < offer.getAmount()) {
            throw new InvalidActionException(buyer.getDisplayName() + " does not have enough ETH for this offer.");
        }
        buyer.getWallet().send(currentUser.getWallet(), offer.getAmount());
        post.setOwner(buyer);
        post.takeOffSale();
        offer.setStatus(Tradable.OFFER_ACCEPTED);
        closeOffers(post, offer);
        addNotification(currentUser, "accepted", "You accepted the offer of " + Wallet.round(offer.getAmount()) + " ETH for post #" + post.getId(), "now");
        addNotification(buyer, "accepted", currentUser.getDisplayName() + " accepted your offer of " + Wallet.round(offer.getAmount()) + " ETH for post #" + post.getId(), "now");
    }

    public void declineOffer(Offer offer) throws InvalidActionException {
        if (!offer.isPending()) {
            throw new InvalidActionException("This offer is already " + offer.getStatus().toLowerCase() + ".");
        } else if (offer.getPost().getOwner() != currentUser) {
            throw new InvalidActionException("You no longer own this post.");
        }
        offer.setStatus(Tradable.OFFER_DECLINED);
        addNotification(offer.getBuyer(), "offer", currentUser.getDisplayName() + " declined your offer of " + Wallet.round(offer.getAmount()) + " ETH", "now");
    }

    private void closeOffers(Post post, Offer keep) {
        for (int i = 0; i < offerCount; i++) {
            if (offers[i].getPost() == post && offers[i] != keep && offers[i].isPending()) {
                offers[i].setStatus(Tradable.OFFER_DECLINED);
            }
        }
    }

    private boolean hasPendingOffer(Post post, Account buyer) {
        for (int i = 0; i < offerCount; i++) {
            if (offers[i].getPost() == post && offers[i].getBuyer() == buyer && offers[i].isPending()) {
                return true;
            }
        }
        return false;
    }

    public Offer[] getOffersReceived() {
        int count = 0;
        for (int i = 0; i < offerCount; i++) {
            if (offers[i].getSeller() == currentUser) {
                count++;
            }
        }
        Offer[] list = new Offer[count];
        int index = 0;
        for (int i = offerCount - 1; i >= 0; i--) {
            if (offers[i].getSeller() == currentUser) {
                list[index] = offers[i];
                index++;
            }
        }
        return list;
    }

    public Offer[] getOffersMade() {
        int count = 0;
        for (int i = 0; i < offerCount; i++) {
            if (offers[i].getBuyer() == currentUser) {
                count++;
            }
        }
        Offer[] list = new Offer[count];
        int index = 0;
        for (int i = offerCount - 1; i >= 0; i--) {
            if (offers[i].getBuyer() == currentUser) {
                list[index] = offers[i];
                index++;
            }
        }
        return list;
    }

    public int getPendingOfferCount() {
        int count = 0;
        for (int i = 0; i < offerCount; i++) {
            if (offers[i].getSeller() == currentUser && offers[i].isPending()) {
                count++;
            }
        }
        return count;
    }

    public Post[] getCollectedBy(Account account) {
        int count = 0;
        for (int i = 0; i < postCount; i++) {
            if (posts[i].getOwner() == account && posts[i].getAuthor() != account) {
                count++;
            }
        }
        Post[] list = new Post[count];
        int index = 0;
        for (int i = 0; i < postCount; i++) {
            if (posts[i].getOwner() == account && posts[i].getAuthor() != account) {
                list[index] = posts[i];
                index++;
            }
        }
        return list;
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
        int count = 0;
        for (int i = 0; i < notificationCount; i++) {
            if (notifications[i].getRecipient() == currentUser) {
                count++;
            }
        }
        Notification[] list = new Notification[count];
        int index = 0;
        for (int i = 0; i < notificationCount; i++) {
            if (notifications[i].getRecipient() == currentUser) {
                list[index] = notifications[i];
                index++;
            }
        }
        return list;
    }

    public int getUnreadCount() {
        int count = 0;
        for (int i = 0; i < notificationCount; i++) {
            if (notifications[i].getRecipient() == currentUser && !notifications[i].isRead()) {
                count++;
            }
        }
        return count;
    }

    public void markAllRead() {
        for (int i = 0; i < notificationCount; i++) {
            if (notifications[i].getRecipient() == currentUser) {
                notifications[i].setRead(true);
            }
        }
    }
}
