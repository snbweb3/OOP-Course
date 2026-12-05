package imutabl.model;

public interface Trackable {
    int MAX_HISTORY = 50;
    String TYPE_SENT = "Sent";
    String TYPE_RECEIVED = "Received";

    void addHistory(Transaction transaction);

    Transaction[] getHistory();

    int getHistoryCount();
}
