package com.ok.javainonevideo.javaCollectionFramework.mapNotPartOfCollectionframework;

//
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapDemo {

    public static void main(String[] args) {
        HashMap<Integer, String> hashMap = new HashMap<>();
        hashMap.put(31, "Ankit");
        hashMap.put(2, "Bob");
        hashMap.put(11, "zubin");
        System.out.println(hashMap);
        String s = hashMap.get(4);

        System.out.println(s);

        System.out.println(hashMap.containsKey(11));
        System.out.println(hashMap.containsValue("Ankit"));

        Set<Integer> keys = hashMap.keySet();
        for(int i: keys) {
            System.out.println(hashMap.get(i));
        }

        Set<Map.Entry<Integer, String>> entries = hashMap.entrySet();

        for(Map.Entry<Integer, String> e :entries) {
            System.out.println(e.getKey() + ":" + e.getValue());
        }

        HashMap<Character, Integer> map = new HashMap<>();
        map.put('z', 0);
        map.put('a', 6);
        map.put('z', 4);
        System.out.println(map);

        // get and put having O(1) time complexity.

        // linkedHashMap mei order maintained hota hai jis order mei put ki hongi ussi order mei hongi
        // linkedHashMap uses doubly linked list to store those entries to maintain order that's why its little bit slow and memory consuming  in comparsion to HashMap
        // letsuppose lru ko implement karna ho toh we can use linkedHashMap HashMap<Integer, String> hashMap = new HashMap<>(accessOrder=true);as its have one field accessOrder so jo recently access hua hoga vo last mei pahuch jayega aur least recently used hoga vo top pe hoga


    }
}
