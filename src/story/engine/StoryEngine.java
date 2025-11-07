package story.engine;

import story.core.*;
import story.creatures.*;
import story.world.*;
import story.ex.*;

public class StoryEngine {
    private final StoryContext context;

    public StoryEngine(StoryContext context) { this.context = context; }

    public void run() {
        // 1) Исследование
        context.prof.doResearch();

        // 2) Классификация происхождения
        context.city.declareOrigins();

        // 3) Обновить состояние города и страх коротышек
        context.city.updateThreatAndFear();

        // 4) Демонстрация того, что educate у дикого не работает
        WildVetrogon anyWild = context.wilds.isEmpty() ? null : context.wilds.get(0);
        if (anyWild != null) {
            try { anyWild.educate(context.city); }
            catch (EducationFailedException e) {
                System.out.println(anyWild.getClass().getSimpleName() + "#" + anyWild.getName() +
                        " educate failed (EducationFailedException): " + e.getMessage());
            }
        }

        // 5) Попытка профессора найти способ (заведомо фейл)
        try { context.prof.tryFindWayEducate(); }
        catch (NoWayToEducateException e) {
            System.out.println("Professor Kozavkin TryFindWayEducate failed: " + e.getMessage());
        }

        // 6) Хулиганства
        if (context.wilds.size() > 1) {
            context.wilds.get(1).bite(context.knop);
            context.wilds.get(1).splashWater(context.nez);
        }

        // 7) Театр/концерт
        context.theater.invertEverything();
        context.theater.tarBenches();
        context.hall.sabotageSounds(Noise.PIG_SQUEAL);
        context.hall.sabotageSounds(Noise.DOG_HOWL);
        context.hall.sabotageSounds(Noise.FROG_CROAK);
        try {
            context.hall.holdConcert();
        } catch (CityChaosException e) {
            System.out.println("ConcertHall holdConcert -> failed (CityChaosException): " + e.getMessage());
        }

        // 8) статья, blame, превращение осла в домашнего
        // используем первого осла
        Donkey someDonkey;
        if (context.donkeys.isEmpty()) {
            someDonkey = new Donkey("Donkey#some");
            context.city.addResident(someDonkey);
        } else {
            someDonkey = context.donkeys.get(0);
        }
        DomesticVetrogon newDomestic = context.knop.readArticle("On Vetrogons", context.nez, someDonkey);
        context.city.addResident(newDomestic);
        context.domestics.add(newDomestic);
        context.knop.blame(context.knop);
        context.knop.admitNotOverlook(context.nez);
        context.nez.doBadDeeds(context.city);
        context.city.describeShorty(context.knop);
        context.knop.getMad();
        context.knop.readyToBeat(context.nez);


        // 9) Трансформация диких обратно в ослов
        TransformationLab lab = new TransformationLab(context.city.getRandom());
        for (int i = context.wilds.size() - 1; i >= 0; i--) {
            WildVetrogon w = context.wilds.get(i);
            try {
                Donkey d = (Donkey) w.transformBack(lab, context.city);
                context.city.removeResident(w);
                context.wilds.remove(i);
                context.city.addResident(d);
                context.donkeys.add(d);
            } catch (TransformationException e) {
                System.out.println("Lab failed: " + e.getMessage());
            }
        }

        // 10) Город приходит в норму => коротышки успокаиваются
        context.city.updateThreatAndFear();

        // 11) Домашние воспитываются без плохих примеров
        for (DomesticVetrogon d : context.domestics) {
            try {
                d.educate(context.city);
            } catch (EducationFailedException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
