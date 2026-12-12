package collections;

import java.util.*;

public class Task01Collections {
    public void run() {
        int[] arr = new int[10];
        Random r = new Random();
        for (int i = 0; i < arr.length; i++) arr[i] = r.nextInt(101);
        System.out.println("1. Массив: " + Arrays.toString(arr));

        List<Integer> list = new ArrayList<>();
        for (int x : arr) list.add(x);
        System.out.println("2. Список: " + list);

        Collections.sort(list);
        System.out.println("3. По возрастанию: " + list);

        Collections.sort(list, Collections.reverseOrder());
        System.out.println("4. По убыванию: " + list);

        Collections.shuffle(list);
        System.out.println("5. Перемешан: " + list);

        Collections.rotate(list, 1);
        System.out.println("6. Сдвиг на 1: " + list);

        List<Integer> unique = new ArrayList<>(new LinkedHashSet<>(list));
        System.out.println("7. Уникальные: " + unique);

        Map<Integer, Integer> cnt = new HashMap<>();
        for (int x : list) cnt.put(x, cnt.getOrDefault(x, 0) + 1);
        List<Integer> dups = new ArrayList<>();
        for (Map.Entry<Integer, Integer> e : cnt.entrySet())
            if (e.getValue() > 1) dups.add(e.getKey());
        System.out.println("8. Дубликаты: " + dups);

        Integer[] back = list.toArray(new Integer[0]);
        System.out.println("9. Массив из списка: " + Arrays.toString(back));

        System.out.println("10. Вхождения: " + cnt);
    }
}