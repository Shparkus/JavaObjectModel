package story.core;
import java.util.*;

public abstract class AbstractCharacter {
    private final UUID id = UUID.randomUUID();
    private final String name;
    private Mood mood = Mood.CALM;
    //private final List<ActionLogEntry> log = new ArrayList<>();

    protected AbstractCharacter(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public Mood getMood() { return mood; }

    public void changeMood(Mood m) {
        this.mood = m;
    }

    protected void print(String s) {
        System.out.println(s);
    }

    /*protected void log(String action, String target, String place, String note) {
        log.add(new ActionLogEntry(name, action, target, place, note, Instant.now()));
    }*/

    public abstract void act(story.engine.StoryContext ctx);

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AbstractCharacter that = (AbstractCharacter) o;
        return Objects.equals(id, that.id) && Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        int h = 1;
        h = 31 * h + id.hashCode();
        h = 31 * h + (name == null ? 0 : name.hashCode());
        return h;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{" + name + "}";
    }
}
