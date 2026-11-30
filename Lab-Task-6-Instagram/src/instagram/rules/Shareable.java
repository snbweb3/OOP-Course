package instagram.rules;

public interface Shareable extends Likeable {
    int maxShares = 80;
    void share();
}
