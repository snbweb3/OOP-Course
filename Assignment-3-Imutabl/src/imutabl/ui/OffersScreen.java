package imutabl.ui;

import java.awt.BorderLayout;
import java.awt.Font;

import imutabl.model.ImutablSystem;
import imutabl.model.Offer;

public class OffersScreen extends Screen {

    public OffersScreen(ImutablSystem system, MainFrame frame) {
        super(system, frame, false);
    }

    public String getTitle() {
        return "Offers";
    }

    public void refresh() {
        clear();
        addMain(header("Offers", system.getPendingOfferCount() + " pending on your posts"), 18);

        addMain(section("OFFERS ON YOUR POSTS"), 8);
        Offer[] received = system.getOffersReceived();
        for (int i = 0; i < received.length; i++) {
            addMain(new OfferRow(received[i], system, frame, true), 10);
        }
        if (received.length == 0) {
            RoundPanel empty = card();
            empty.add(Theme.label("No offers on your posts yet", Font.PLAIN, 14, Theme.MUTED), BorderLayout.CENTER);
            addMain(empty, 10);
        }

        addMain(section("OFFERS YOU MADE"), 8);
        Offer[] made = system.getOffersMade();
        for (int i = 0; i < made.length; i++) {
            addMain(new OfferRow(made[i], system, frame, false), 10);
        }
        if (made.length == 0) {
            RoundPanel empty = card();
            empty.add(Theme.label("You have not made any offers", Font.PLAIN, 14, Theme.MUTED), BorderLayout.CENTER);
            addMain(empty, 10);
        }
        done();
    }
}
