package com.ok.javainonevideo.javaCollectionFramework.list.arrayList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        int[] arr = new int[10];  // array of fixed size

        List<Integer> li = new ArrayList<>(15);
        li.add(1);
        li.add(2);
        li.add(3);
        li.add(4);
        li.remove(3); // this will remove what is at index 3
        li.remove(Integer.valueOf(1));  // this will remove 1
        System.out.println(li);

        System.out.println(li.get(2)); // random access takes O(1) complexity


        ArrayList<String> list = new ArrayList<>(15); // dynamic array of default initial capacity 10

        list.add("Ram");
        list.add("Shyam");
        list.add("Gopu");
        list.add("zia");
        list.add(2, "romi"); // 2nd index pe romi daalkar sabki shift kar dega

        list.set(3, "jubin");
        System.out.println(list.size());

        System.out.println(list.get(3));
        System.out.println(list);

        for(String i: list){
            System.out.println(i);
        }

        list.remove(1);
        System.out.println(list.contains("Gopu"));
        System.out.println(list.contains("romi"));


        // ArrayList<String> week =  Arrays.asList("Monday", "Tuesday");  // Arrays.asList returning a fixed size list but storing it in ArrayList not possible
        // String[] we = {"Mon", "Tue"};
        // List<String> w =  Arrays.asList(we);
        // w.add("wednesday");  // Arrays.asList Returns a fixed-size list so its fixed but we can still modify the existing list


        // List<Integer> numbers = List.of(5,2,6,4); // Returns an unmodifiable list containing four elements
        // li.addAll(numbers);

        Collections.sort(list);
        System.out.println(list);

        // Time complexity
        // Access by index or random access takes is O(1) complexity
        // Adding an element is O(n)
        // Removing an element is O(n)
        // Iteration takes O(n)



    }
}
