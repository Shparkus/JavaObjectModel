package story.creatures;
import story.core.*;
import story.engine.TransformationLab;
import story.ex.TransformationException;
import story.world.City;

public class Donkey extends AbstractCharacter implements Transformable {
    public Donkey(String name) { super(name); }

    public void bray() { print("Donkey " + getName() + " brays"); }

    @Override
    public AbstractCharacter transformBack(TransformationLab lab, City city) throws TransformationException {
        return this;
    }

    @Override
    public void act(story.engine.StoryContext ctx) {
    }
}
