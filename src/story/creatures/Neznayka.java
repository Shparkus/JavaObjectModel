package story.creatures;
import story.core.*;
import story.world.City;


public class Neznayka extends Shorty {
    public Neznayka(String name, int softness) { super(name, softness); }

    public DomesticVetrogon turnDonkeyIntoShorty(Donkey d) {
        print("Neznayka turn donkey into shorty");
        return new DomesticVetrogon("DomesticFrom_" + d.getName(), 80);
    }

    public void doBadDeeds(City city) {
        city.makeChaos();
        print("Neznayka did bad dids");
    }
}
