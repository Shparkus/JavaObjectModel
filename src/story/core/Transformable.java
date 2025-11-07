package story.core;

import story.ex.TransformationException;
import story.world.City;
import story.engine.TransformationLab;

public interface Transformable {
    AbstractCharacter transformBack(TransformationLab lab, City city) throws TransformationException;
}
