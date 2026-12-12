package words;

import java.util.HashMap;
import java.util.Map;

public class Task04WordFrequency {
    public void run() {
        String text = "Hello world hello World HELLO java Java world";
        System.out.println("Текст: " + text);
        Map<String, Integer> freq = new HashMap<>();
        for (String w : text.toLowerCase().split("\\W+")) {
            if (!w.isEmpty()) freq.put(w, freq.getOrDefault(w, 0) + 1);
        }
        System.out.println("Частота: " + freq);
    }
}