package story.world;
import story.world.SubjectStatus;

public class Theater extends Place {
    public Theater(String name, City city) { super(name, city); }
    private SubjectStatus benches = SubjectStatus.NORMAL;
    private SubjectStatus chairs = SubjectStatus.NORMAL;

    public void invertEverything() {
        chairs = SubjectStatus.RIPPED;
        System.out.println("Theater: everything turned inside out.");
    }

    public void tarBenches() {
        benches = SubjectStatus.RIPPED;
        System.out.println("Theater: benches smeared with tar.");
    }
}
