package story.world;

import story.core.*;
import story.creatures.*;
import java.util.*;

public class City {
    private final String name;
    private CityState state = CityState.NORMAL_LIFE;
    private final List<AbstractCharacter> residents = new ArrayList<>();
    private final List<Place> places = new ArrayList<>();
    private final Random rnd;

    public City(String name, long seed) {
        this.name = name;
        this.rnd = new Random(seed);
    }

    public String getName() { return name; }
    public CityState getState() { return state; }
    public Random getRandom() { return rnd; }

    public void addResident(AbstractCharacter c) { residents.add(c); }
    public void removeResident(AbstractCharacter c) { residents.remove(c); }
    public List<AbstractCharacter> getResidents() { return Collections.unmodifiableList(residents); }

    public void addPlace(Place p) { places.add(p); }

    public boolean hasWildVetrogons() {
        for (AbstractCharacter c : residents) if (c instanceof WildVetrogon) return true;
        return false;
    }


    public AbstractCharacter findAnyShortyOrElse(AbstractCharacter fallback) {
        for (AbstractCharacter c : residents) if (c instanceof Shorty) return c;
        return fallback;
    }

    public void declareOrigins() {
        boolean hasWild = false, hasDomestic = false;
        for (AbstractCharacter c : residents) {
            if (c instanceof Vetrogon v) {
                Vetrogon.Origin o = v.origin();
                if (o.kind() == VetrogonKind.WILD) hasWild = true;
                if (o.kind() == VetrogonKind.DOMESTIC) hasDomestic = true;
            }
        }
        if (hasWild) System.out.println("Wild vetrogons are those who came from donkeys.");
        if (hasDomestic) System.out.println("Domestic vetrogons are those who came from simple shorties.");
    }


    public void updateThreatAndFear() {
        boolean danger = hasWildVetrogons();
        CityState newState = danger ? CityState.CHAOS : CityState.NORMAL_LIFE;
        if (newState != state) {
            System.out.println("City: state -> " + newState);
            state = newState;
        }
        for (AbstractCharacter c : residents) {
            if (c instanceof Shorty s) {
                s.setFrightened(danger);
            }
        }
    }


    /*
    public void declareOrigins() {
        boolean hasWild = false, hasDomestic = false;
        for (AbstractCharacter c : residents) {
            if (c instanceof WildVetrogon) hasWild = true;
            if (c instanceof DomesticVetrogon) hasDomestic = true;
        }
        if (hasWild) System.out.println("Wild vetrogons are those who came from donkeys.");
        if (hasDomestic) System.out.println("Domestic vetrogons are those who came from simple shorties.");
    }
    */

    public void describeShorty(Shorty shorty) {
        if (shorty.getSoftness() > 60) {
            System.out.println("City describes " + shorty.getName()  + " as quiet, modest, unable to offend even a fly");
        } else {
            System.out.println("City describes " + shorty.getName() + " as not quiet, not modest, able to offend even a shorty");
        }
    }

    public void makeChaos(){
        state = CityState.CHAOS;
    }
}