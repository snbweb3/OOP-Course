package imutabl.model;

import imutabl.exceptions.InvalidActionException;

public interface Tradable {
    double MIN_PRICE = 0.001;
    int MAX_OFFERS = 50;
    String OFFER_PENDING = "Pending";
    String OFFER_ACCEPTED = "Accepted";
    String OFFER_DECLINED = "Declined";

    boolean isForSale();

    double getPrice();

    Account getOwner();

    void setOwner(Account owner);

    boolean isCollected();

    void putOnSale(double price) throws InvalidActionException;

    void takeOffSale();
}
