package story.creatures;

import story.core.*;

public class Knopochka extends Shorty {
    public Knopochka(String name, int softness) { super(name, softness); }
    AbstractCharacter blame_target;
    AbstractCharacter overlook_target;

    public void blame(AbstractCharacter target) {
        blame_target = target;
        print("Knopochka blame " + target.getName());
    }

    public void overlook(AbstractCharacter target) {
        overlook_target = target;
    }

    public void admitNotOverlook(AbstractCharacter n) {
        if (overlook_target == null) {
            print("Knopochka didnt overlook " + n.getName());
        }
    }

    public void getMad() {
        changeMood(Mood.ANGRY);
        print("Knopochka is mad");
    }

    public void readyToBeat(AbstractCharacter n) {
        blame_target = n;
        print("Knopochka ready to beat" + n.getName());
    }

    public DomesticVetrogon readArticle(String title, Neznayka n, Donkey someDonkey) {
        print("Knopochka reads article: " + title);
        blame(n);
        return n.turnDonkeyIntoShorty(someDonkey);
    }
}
