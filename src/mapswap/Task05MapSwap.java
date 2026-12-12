package mapswap;

import java.util.HashMap;
import java.util.Map;

public class Task05MapSwap {
    public void run() {
        Map<String, Integer> m = new HashMap<>();
        m.put("one", 1); m.put("two", 2); m.put("three", 3);
        System.out.println("Было: " + m);
        System.out.println("Стало: " + swap(m));
    }

    public <K, V> Map<V, K> swap(Map<K, V> map) {
        Map<V, K> res = new HashMap<>();
        for (Map.Entry<K, V> e : map.entrySet()) res.put(e.getValue(), e.getKey());
        return res;
    }
}