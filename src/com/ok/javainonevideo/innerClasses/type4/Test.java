package com.ok.javainonevideo.innerClasses.type4;

// Type 4 -> local inner class demonstration
public class Test {
    public static void main(String[] args) {
        Hotel hotel = new Hotel("Sunshine", 10, 5);

        hotel.reserveRoom("Dhruv", 2);
        System.out.println(hotel.getAvailableRooms());

        hotel.reserveRoom("Anuj", 3);
        System.out.println(hotel.getAvailableRooms());

        hotel.reserveRoom("pammi", 3);
        System.out.println(hotel.getAvailableRooms());



    }
}
