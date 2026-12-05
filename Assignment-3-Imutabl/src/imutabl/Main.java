package imutabl;

import imutabl.model.ImutablSystem;
import imutabl.ui.MainFrame;
import imutabl.ui.Theme;

public class Main {

    public static void main(String[] args) {
        Theme.apply();
        ImutablSystem system = new ImutablSystem();
        MainFrame frame = new MainFrame(system);
        frame.setVisible(true);
    }
}
