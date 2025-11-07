package story.creatures;

import story.core.*;
import story.ex.EducationFailedException;
import story.ex.TransformationException;
import story.world.City;
import story.engine.TransformationLab;
import java.util.Random;


public class WildVetrogon extends Donkey implements Vetrogon, Mischievous, Educable, Transformable {
    private final Intelligence intelligence = Intelligence.STUPID;

    public WildVetrogon(String name) { super(name); }

    @Override public VetrogonKind getKind() { return VetrogonKind.WILD; }
    @Override public String getOrigin() { return "donkeys"; }
    @Override public Intelligence getIntelligence() { return intelligence; }

    @Override public void hit(AbstractCharacter t) {
        t.changeMood(Mood.ANGRY);
        print("WildVetrogon " + getName() + " hits " + t.getName());
    }
    @Override public void push(AbstractCharacter t) {
        t.changeMood(Mood.ANGRY);
        print("WildVetrogon " + getName() + " pushes " + t.getName());
    }
    @Override public void bite(AbstractCharacter t) {
        t.changeMood(Mood.ANGRY);
        print("WildVetrogon " + getName() + " bites " + t.getName());
    }
    @Override public void splashWater(AbstractCharacter t) {
        t.changeMood(Mood.ANGRY);
        print("WildVetrogon " + getName() + " splashes water on " + t.getName());
    }

    @Override public void educate(City city) throws EducationFailedException {
        throw new EducationFailedException();
    }

    @Override public AbstractCharacter transformBack(TransformationLab lab, City city) throws TransformationException {
        return lab.transform(this);
    }

    @Override public void mischiefTick(City city) {
        Random r = city.getRandom();
        AbstractCharacter target = city.findAnyShortyOrElse(this);
        int k = r.nextInt(4);
        switch (k) {
            case 0 -> hit(target);
            case 1 -> push(target);
            case 2 -> bite(target);
            default -> splashWater(target);
        }
    }
}
