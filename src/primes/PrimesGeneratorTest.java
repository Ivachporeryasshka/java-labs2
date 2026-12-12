package primes;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class PrimesGeneratorTest {
    public static void run(int n) {
        List<Integer> primes = new ArrayList<>();
        Iterator<Integer> it = new PrimesGenerator(n).iterator();
        System.out.print("Прямой порядок: ");
        while (it.hasNext()) {
            int p = it.next();
            primes.add(p);
            System.out.print(p + " ");
        }
        System.out.println();
        System.out.print("Обратный порядок: ");
        for (int i = primes.size() - 1; i >= 0; i--) System.out.print(primes.get(i) + " ");
        System.out.println();
    }
}