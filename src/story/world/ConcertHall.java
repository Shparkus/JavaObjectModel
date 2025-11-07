package story.world;

import story.core.Noise;
import story.ex.CityChaosException;
public class ConcertHall extends Place {
    public ConcertHall(String name, City city) { super(name, city); }
    private Noise noise = Noise.NONE;

    public void sabotageSounds(Noise noiseMade) {
        noise = noiseMade;
        System.out.println("ConcertHall: instead of music " + noiseMade + ".");
    }

    public void holdConcert() {
        if (city.getState() == story.core.CityState.CHAOS || noise != Noise.NONE) {
            throw new CityChaosException("Concert sabotaged due to city chaos");
        }
        System.out.println("ConcertHall: music plays");
    }
}
