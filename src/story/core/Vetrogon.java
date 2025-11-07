package story.core;

import story.world.City;

public interface Vetrogon {
    VetrogonKind getKind();
    String getOrigin();
    Intelligence getIntelligence();
    void mischiefTick(City city);

    record Origin(VetrogonKind kind, String from) {}
    default Origin origin() {
        return new Origin(getKind(), getOrigin());
    }
}
