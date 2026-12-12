package humans;

import java.util.Comparator;

public class HumanComparatorByLastName implements Comparator<Human> {
    @Override
    public int compare(Human a, Human b) {
        return a.getLast().compareTo(b.getLast());
    }
}