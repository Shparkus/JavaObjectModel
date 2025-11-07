package story.creatures;
import story.core.*;
import story.ex.EducationFailedException;
import story.ex.TransformationException;
import story.world.City;
import story.engine.TransformationLab;
import java.util.Random;

public class DomesticVetrogon extends Shorty implements Vetrogon, Mischievous, Educable, Transformable {
    private final Intelligence intelligence = Intelligence.SENSIBLE;
    private Behaviour behaviour = Behaviour.GOOD;

    public DomesticVetrogon(String name, int softness) { super(name, softness); }

    @Override public VetrogonKind getKind() { return VetrogonKind.DOMESTIC; }
    @Override public String getOrigin() { return "simple shorties"; }
    @Override public Intelligence getIntelligence() { return intelligence; }

    @Override public void hit(AbstractCharacter t) {
        if (behaviour == Behaviour.BAD) {
            t.changeMood(Mood.ANGRY);
            print("DomesticVetrogon " + getName() + " hits " + t.getName());
        }
    }
    @Override public void push(AbstractCharacter t) {
        if (behaviour == Behaviour.BAD) {
            t.changeMood(Mood.ANGRY);
            print("DomesticVetrogon " + getName() + " pushes " + t.getName());
        }
    }
    @Override public void bite(AbstractCharacter t) {
        if (behaviour == Behaviour.BAD) {
            t.changeMood(Mood.ANGRY);
            print("DomesticVetrogon " + getName() + " bites " + t.getName());
        }
    }
    @Override public void splashWater(AbstractCharacter t) {
        if (behaviour == Behaviour.BAD) {
            t.changeMood(Mood.ANGRY);
            print("DomesticVetrogon " + getName() + " splashes water on " + t.getName());
        }
    }

    @Override public void educate(City city) throws EducationFailedException {
        if (city.hasWildVetrogons() && city.getRandom().nextBoolean()) {
            print("Shorty " + getName() + " adopts bad");
            behaviour = Behaviour.BAD;
            mischiefTick(city);
        } else {
            print("Shorty " + getName() + " adopts good");
            behaviour = Behaviour.GOOD;
            print("Domestic vetrogons see no bad examples and become good shorties again");
        }
    }

    @Override public AbstractCharacter transformBack(TransformationLab lab, City city) throws TransformationException {
        return this;
    }

    @Override public void mischiefTick(City city) {
        // если есть дикари, хулиганят
        behaviour = Behaviour.BAD;
        Random r = city.getRandom();
        AbstractCharacter target = city.findAnyShortyOrElse(this);
        if (r.nextBoolean()) {
            push(target);
        } else splashWater(target);
    }
}
