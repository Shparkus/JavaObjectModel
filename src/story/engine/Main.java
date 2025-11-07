package story.engine;

import story.world.*;
import story.creatures.*;

public class Main {
    public static void main(String[] args) {
        long seed = 43; // 123
        City city = new City("City", seed);
        Theater theater = new Theater("Big Theater", city);
        ConcertHall hall = new ConcertHall("Grand Hall", city);
        city.addPlace(theater); city.addPlace(hall);

        ProfessorKozavkin prof = new ProfessorKozavkin("ProfessorKozavkin", 50);
        Knopochka knop = new Knopochka("Knopochka", 80);
        Neznayka nez = new Neznayka("Neznayka", 40);

        city.addResident(prof);
        city.addResident(knop);
        city.addResident(nez);

        // Начальные существа
        WildVetrogon w1 = new WildVetrogon("Wild#1");
        WildVetrogon w2 = new WildVetrogon("Wild#2");
        DomesticVetrogon dom1 = new DomesticVetrogon("Domestic#1", 85);
        Donkey donkey1 = new Donkey("Donkey#1");

        city.addResident(w1);
        city.addResident(w2);
        city.addResident(dom1);
        city.addResident(donkey1);

        StoryContext context = new StoryContext(city, theater, hall, prof, knop, nez);
        context.wilds.add(w1);
        context.wilds.add(w2);
        context.domestics.add(dom1);
        context.donkeys.add(donkey1);

        new StoryEngine(context).run();
    }
}
