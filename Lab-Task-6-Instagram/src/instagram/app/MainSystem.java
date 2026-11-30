package instagram.app;

import instagram.core.ReelPost;
import instagram.rules.Shareable;

public class MainSystem {
    public static void main(String[] args) {
        ReelPost r1 = new ReelPost("Abc", "Travel", 150, 20, 40000, 45, false);
        ReelPost r2 = new ReelPost("Xyz", "Fashion", 150, 20, 1000000, 45, true);
        ReelPost r3 = new ReelPost("Abc", "Fly", 150, 20, 200, 45, true);

        r1.like();
        r1.share();
        r1.display();

        Shareable content = r2;
        content.like();
        content.share();
        r2.display();

        r3.display();
        r3.addView();
        r3.setCopyright(false);
        r3.display();

        SignIn s = new SignIn("Sania", "3947");
        System.out.println(s.login("Laiba", "2233"));
        System.out.println(s.login("Esha", "4567"));
        System.out.println(s.login("Sania", "3947"));

        r2.resetEngagement();
        System.out.println("Duration of r1: " + r1.getDuration());
        System.out.println("Is r2 viral: " + r2.isViral());
    }
}
