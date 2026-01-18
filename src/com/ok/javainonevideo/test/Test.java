package com.ok.javainonevideo.test;

public class Test {

    public static void main(String[] args) {
//        Car car = new Car();
//        car.setBrand("Mahindra");
//        car.setModel("Xuv");
//        car.setColor("Black");
//        System.out.println(car.getSpeed());
//        car.accelerate(5);
//        System.out.println(car.getSpeed());
//        System.out.println(car.getBrand() + " " + car.getModel() + " " + car.getColor());
//        car.setModel("Electric SUV");
//        System.out.println(car.getBrand() + " " + car.getModel() + " " + car.getColor());
//

        Animal a1 = new Cat();
        Cat a = new Cat();
        System.out.println(a.name);
        a.makeSound();
        a.name = "puri";
        Cat cat = makeCatNameUpperCase(a);
        System.out.println(cat.name);
        System.out.println(a.name);

        System.out.println(sum(1,3,5,7));

        System.out.println(isPrime(13));



    }

    public static Cat makeCatNameUpperCase(Cat cat) {
        cat.name = cat.name.toUpperCase();
        return cat;
    }

    public static int sum(int ...a) { // variable args concept
        int res = 0;
        for(int i: a){
            res += i;
        }
        return res;
    }

    public static boolean isPrime(int num) {
        int res = 0;
        for(int i = 1; i <= num / 2; i++) {
            if(num % i == 0){
                res += 1;
            }
        }

        return res == 1;
    }
}
