package com.ok.javainonevideo.controlflow;

public class Test {
    public static void main(String[] args) {
        // ternery operator
        // result = (condition) ? valueIfTrue : valueIfFalse;

        int a = 1;
        String isEven = (a % 2 == 0) ? "yes" : "No";
        System.out.println(isEven);

        // loops

        for (int i = 0; i<= 100; i++) {
            System.out.println("Hello");
        }

        System.out.println();
        int i = 0;
        while (i <= 100){
            System.out.println("Hello");
            i++;
        }

        i = 1;
        do{
            System.out.println(i);
            i++;
        }while(i <= 100);


        // agar humare pass same type data hai aur size fixed hai toh array use kar skte hai

        // int[] num; // Recommended style
        // OR

        int number[]; // Allowed, but less common

        int[] num = new int[5];
        num[4] = 3;
        int[] number1 = {0,1,1,2,3};
        for(i = 0; i < 5; i++){
            System.out.println(num[i]);
        }

        System.out.println();

        for(int x: num){
            System.out.println(x);
        }



    }
}
