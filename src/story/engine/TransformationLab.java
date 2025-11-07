package story.engine;

import story.creatures.*;
import story.ex.TransformationException;
import java.util.Random;


public class TransformationLab {
    private final Random rnd;
    public TransformationLab(Random rnd) { this.rnd = rnd; }

    public Donkey transform(WildVetrogon w) throws TransformationException {
        if (rnd.nextDouble() < 0.9) {
            Donkey d = new Donkey("DonkeyFrom_" + w.getName());
            System.out.println("Lab: " + w.getName() + " -> Donkey (success)");
            return d;
        }
        throw new TransformationException("Lab failed to transform " + w.getName());
    }
}
