package story.core;

import story.core.AbstractCharacter;

public interface Mischievous {
    void hit(AbstractCharacter target);
    void push(AbstractCharacter target);
    void bite(AbstractCharacter target);
    void splashWater(AbstractCharacter target);
}