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

        // get and put having O(1) time complexity.

    }
}
