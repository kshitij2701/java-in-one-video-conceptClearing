package com.ok.javainonevideo.collectionframework;

import java.util.*;

public class CF {
    public static void main(String[] args) {
        List<Integer> arrayList = new ArrayList(); // 10 size ka
        arrayList.add(1);
        arrayList.add(13);
        arrayList.add(35);
        System.out.println(arrayList.contains(35));
        System.out.println(arrayList.get(1));

        ArrayList<Integer> arrayList2 = new ArrayList();
        arrayList2.add(1);
        arrayList2.add(13);
        arrayList2.add(35);

        arrayList.addAll(arrayList2);
        System.out.println(arrayList);

        // List kya hai ek interface jise implement kon kar rha hai -> ArrayList  & Linked List
        // Set --> HashSet & LinkedHashSet maintains order
        // Map --> HashMap & LinkedHashMap

        List<Integer> list = new LinkedList();
        list.add(1);
        list.add(2);
        System.out.println(list);


        Set<Integer> set = new HashSet();
        set.add(1);
        set.add(2);
        set.add(3);
        System.out.println(set.contains(2));

        Map<Integer, String> map = new HashMap();
        map.put(1, "Ashish");
        map.put(2, "Bilal");
        map.put(3, "zubain");
        System.out.println(map.get(2));
    }
}
