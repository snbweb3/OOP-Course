package imutabl.model;

public interface Blockable {
    String STATUS_ACTIVE = "Active";
    String STATUS_BLOCKED = "Blocked";

    void block();

    void unblock();

    boolean isBlocked();

    String getStatus();
}
