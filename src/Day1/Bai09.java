package Day1;

import java.util.LinkedHashMap;
import java.util.Map;

public class Bai09 {
    static Map<Character, Integer> demKyTu(String s) {
        Map<Character, Integer> count = new LinkedHashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            count.put(c, count.getOrDefault(c, 0) + 1);
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(demKyTu("banana"));   // {b=1, a=3, n=2}
    }
}