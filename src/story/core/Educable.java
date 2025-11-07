package story.core;

import story.ex.EducationFailedException;
import story.world.City;

public interface Educable {
    void educate(City city) throws EducationFailedException;
}