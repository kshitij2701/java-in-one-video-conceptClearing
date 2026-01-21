package com.ok.javainonevideo.javaCollectionFramework.list.vector;


// vector is just like ArrayList but its Synchronised or Thread safe.

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Vector;

public class Test {

    public static void main(String[] args) {
        Vector<Integer> vector = new Vector<>();
        System.out.println(vector.capacity());  // this gives the initial capacity of vector but there's no way to fetch the capacity of Arraylist
        vector.add(1);
        vector.add(2);
        vector.add(3);
        vector.add(4);
        vector.add(5);
        vector.addAll(Arrays.asList(8, 9, 10));
        System.out.println(vector);
    }
}
