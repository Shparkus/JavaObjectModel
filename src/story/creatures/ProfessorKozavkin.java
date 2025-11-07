package story.creatures;

import story.core.*;
import story.ex.NoWayToEducateException;

public class ProfessorKozavkin extends Shorty {
    public ProfessorKozavkin(String name, int softness) { super(name, softness); }
    private ResearchStatus researchStatus = ResearchStatus.NONE;

    public void doResearch() {
        researchStatus = ResearchStatus.IN_PROCCESS;
        print("Professor Kozavkin does science research.");
    }

    public void tryFindWayEducate() throws NoWayToEducateException {
        researchStatus = ResearchStatus.FAILED;
        throw new NoWayToEducateException("No way found to educate wild vetrogons yet");
    }
}