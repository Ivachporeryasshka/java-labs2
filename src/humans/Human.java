package humans;

public class Human implements Comparable<Human> {
    private String first, last;
    private int age;

    public Human(String first, String last, int age) {
        this.first = first; this.last = last; this.age = age;
    }

    public String getFirst() { return first; }
    public String getLast() { return last; }
    public int getAge() { return age; }

    @Override
    public int compareTo(Human o) {
        int c = first.compareTo(o.first);
        if (c != 0) return c;
        c = last.compareTo(o.last);
        if (c != 0) return c;
        return Integer.compare(age, o.age);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Human h)) return false;
        return age == h.age && first.equals(h.first) && last.equals(h.last);
    }

    @Override
    public int hashCode() { return 31 * (31 * first.hashCode() + last.hashCode()) + age; }

    @Override
    public String toString() { return first + " " + last + " (" + age + ")"; }
}