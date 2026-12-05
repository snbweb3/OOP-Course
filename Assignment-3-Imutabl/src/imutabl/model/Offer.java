package imutabl.model;

public class Offer {
    private Post post;
    private Account buyer;
    private Account seller;
    private double amount;
    private String status;
    private String time;

    public Offer() {
        post = null;
        buyer = null;
        seller = null;
        amount = 0;
        status = Tradable.OFFER_PENDING;
        time = "now";
    }

    public Offer(Post post, Account buyer, Account seller, double amount, String time) {
        this.post = post;
        this.buyer = buyer;
        this.seller = seller;
        this.amount = amount;
        this.time = time;
        status = Tradable.OFFER_PENDING;
    }

    public Post getPost() {
        return post;
    }

    public Account getBuyer() {
        return buyer;
    }

    public Account getSeller() {
        return seller;
    }

    public double getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTime() {
        return time;
    }

    public boolean isPending() {
        return status.equalsIgnoreCase(Tradable.OFFER_PENDING);
    }
}
