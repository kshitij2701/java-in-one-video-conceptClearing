package com.ok.javainonevideo.javaCollectionFramework.list.linkedList;


// linked list can be used as a list, also we can implement it like stack LIFO behaviour
import org.w3c.dom.Node;
import java.util.Arrays;
import java.util.LinkedList;

public class Test {

    public static void main(String[] args) {

        // using linked list like list and its like doubly linked list
        LinkedList<Integer> linkedlist = new LinkedList<>();
        linkedlist.add(1);
        linkedlist.add(4);
        linkedlist.add(1, 7);
        linkedlist.add(8);
        linkedlist.add(9);

        System.out.println(linkedlist.get(2));
        linkedlist.addFirst(0);
        linkedlist.addLast(10);
        System.out.println(linkedlist);
        linkedlist.remove(Integer.valueOf(4));
        linkedlist.removeFirst();
        System.out.println(linkedlist);

        for(Integer n: linkedlist){
            System.out.println(n);
        }

        linkedlist.removeIf(x -> x % 2 == 0);
        System.out.println(linkedlist);

        // on the fly koi linked list create karni hai toh
        LinkedList<String> animals = new LinkedList<>(Arrays.asList("Cat", "Dog", "Cow", "Horse", "Lion"));
        LinkedList<String> animalsToRemove = new LinkedList<>(Arrays.asList("Horse", "Lion"));
        animals.removeAll(animalsToRemove);
        System.out.println(animals);

//        Node node1 = new Node();
//        Node node2 = new Node();
//        node1.value = 10;
//        node1.next = node2;
//        node2.value = 5;
//        node2.next = null;
//
//        System.out.println(node1.value);
//        System.out.println(node1.next);
//        System.out.println(node2.value);
//        System.out.println(node2.next);


        // Time complexity
        // Access by index or random access takes is O(n) complexity as its each node is just holding value and pointer to next and prev  its not like contigious manner in ArrayList
        // Adding an element is O(1)   // as after addding there is no shifting of elements happening here
        // Removing an element is O(n) // as after deleting there is no shifting of elements happening here
        // Iteration takes O(n)


    }
}

//class Node {
//
//    public int value;
//    public Node next;
//}
