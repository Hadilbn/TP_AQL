package org.example.tp1;

import java.util.HashMap;
import java.util.Map;

public class Exo2Correction {
    public static boolean isAnagram(String s1, String s2) {
        if (s1 == null || s2 == null) {
            throw new NullPointerException("Strings must not be null");
        }
        if (s1.length() != s2.length()) {
            return false;
        }
        Map<Character, Integer> map1 = new HashMap<>();
        Map<Character, Integer> map2 = new HashMap<>();

        for (int i = 0; i < s1.length(); i++) {
            char c1 = s1.charAt(i);
            map1.put(c1, map1.getOrDefault(c1, 0) + 1);

            char c2 = s2.charAt(i);
            map2.put(c2, map2.getOrDefault(c2, 0) + 1);
        }
        return map1.equals(map2);
    }
}