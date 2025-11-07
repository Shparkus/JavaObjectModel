package story.engine;

import story.world.*;
import story.creatures.*;
import java.util.*;

public class StoryContext {
    public final City city;
    public final Theater theater;
    public final ConcertHall hall;
    public final ProfessorKozavkin prof;
    public final Knopochka knop;
    public final Neznayka nez;
    public final List<WildVetrogon> wilds = new ArrayList<>();
    public final List<DomesticVetrogon> domestics = new ArrayList<>();
    public final List<Donkey> donkeys = new ArrayList<>();


    public StoryContext(City city, Theater theater, ConcertHall hall,
                        ProfessorKozavkin prof, Knopochka knop, Neznayka nez) {
        this.city = city;
        this.theater = theater;
        this.hall = hall;
        this.prof = prof;
        this.knop = knop;
        this.nez = nez;
    }
}
