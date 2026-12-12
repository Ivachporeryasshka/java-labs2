package humans;

import java.util.*;

public class Task03Humans {
    public void run() {
        List<Human> list = new ArrayList<>();
        list.add(new Human("Иван", "Иванов", 25));
        list.add(new Human("Пётр", "Петров", 30));
        list.add(new Human("Анна", "Сидорова", 22));
        list.add(new Human("Мария", "Иванова", 28));
        list.add(new Human("Иван", "Иванов", 25));
        list.add(new Human("Сергей", "Смирнов", 35));
        System.out.println("Список: " + list);

        System.out.println("\nHashSet: " + new HashSet<>(list));
        System.out.println("LinkedHashSet: " + new LinkedHashSet<>(list));
        System.out.println("TreeSet (Comparable): " + new TreeSet<>(list));

        TreeSet<Human> byLast = new TreeSet<>(new HumanComparatorByLastName());
        byLast.addAll(list);
        System.out.println("TreeSet по фамилии: " + byLast);

        TreeSet<Human> byAge = new TreeSet<>(new Comparator<Human>() {
            @Override public int compare(Human a, Human b) {
                return Integer.compare(a.getAge(), b.getAge());
            }
        });
        byAge.addAll(list);
        System.out.println("TreeSet по возрасту (анонимный компаратор): " + byAge);

        System.out.println("\n=== Объяснение ===");
        System.out.println("HashSet: порядок не гарантирован, хеш-таблица, дубли по equals/hashCode");
        System.out.println("LinkedHashSet: порядок вставки сохранён, тоже хеш-таблица + список");
        System.out.println("TreeSet: сортировка через Comparable или Comparator, красно-чёрное дерево");
        System.out.println("Дубликат Ивана Иванова удалён во всех Set, т.к. equals/hashCode совпадают");
    }
}