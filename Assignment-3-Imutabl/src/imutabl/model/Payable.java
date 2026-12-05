package imutabl.model;

import imutabl.exceptions.InsufficientBalanceException;

public interface Payable {
    double MIN_AMOUNT = 0.001;
    String NETWORK = "Base";

    void send(Wallet receiver, double amount) throws InsufficientBalanceException;

    void receive(String senderName, double amount);

    double getBalance();
}
