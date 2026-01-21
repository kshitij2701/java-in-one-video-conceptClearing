package com.ok.javainonevideo.javaCollectionFramework.list.stack;

import java.util.Stack;

// stack extending vector, its follow LIFO and its thread safe or synchronized.
public class Test {

    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();

        // stack behaviour
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
        s.push(5);

        System.out.println(s);
        s.pop();
        s.pop();
        System.out.println(s.peek()); // returns the top of element of stack.

        // but it extending vector so its having additional features of vector which it offers
        s.addFirst(0);
        s.addLast(10);
        System.out.println(s);

        int search = s.search(3);  // here its one based indexing
        System.out.println(search);

    }
}
