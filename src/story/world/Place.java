package story.world;

import story.core.AbstractCharacter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


public abstract class Place {
    protected final String name;
    protected final City city;
    protected final List<AbstractCharacter> occupants = new ArrayList<>();

    protected Place(String name, City city) {
        this.name = name; this.city = city;
    }

    public String getName() { return name; }

//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (!(o instanceof Place p)) return false;
//        return Objects.equals(name, p.name) && Objects.equals(city, p.city);
//    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Place that = (Place) o;
        return Objects.equals(name, that.name) && Objects.equals(city, that.city);
    }

    @Override
    public int hashCode() {
        int h = 1;
        h = 31 * h + (city == null ? 0 : city.hashCode());
        h = 31 * h + (name == null ? 0 : name.hashCode());
        return h;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{" + name + "}";
    }
}
