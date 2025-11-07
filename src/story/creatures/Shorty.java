package story.creatures;

import story.core.*;

public class Shorty extends AbstractCharacter {
    private final int softness;
    private boolean frightened;

    public Shorty(String name, int softness) {
        super(name);
        this.softness = softness;
        this.frightened = false;
    }

    public void setFrightened(boolean flag) {
        this.frightened = flag;
        if (flag) {
            print("Shorty " + getName() + " is frightened");
        } else print("Shorty " + getName() + " is calm");
    }

    public int getSoftness() { return softness; }

    public boolean isFrightened() { return frightened; }

    @Override
    public void act(story.engine.StoryContext ctx) {
        // do nothing
    }
}
