package com.ok.javainonevideo.innerClasses.type4;

public class Hotel {

    private String name;
    private int totalRooms;
    private int reservedRooms;

    private int availableRooms;

    public int getAvailableRooms() {
        return availableRooms;
    }

    public Hotel(String name, int totalRooms, int reservedRooms) {
        this.name = name;
        this.totalRooms = totalRooms;
        this.reservedRooms = reservedRooms;
    }

    public void reserveRoom(String guestName, int noOfRooms){

        // local inner class
        class ValidateReservation{
            boolean validate() {
                if(guestName == null || guestName.isBlank()){
                    System.out.println("Guest name can't be blank");
                    return false;
                }
                if(noOfRooms < 0){
                    System.out.println("no of rooms should be positive to make reservation");
                    return false;
                }
                if(noOfRooms > (totalRooms - reservedRooms)){
                    System.out.println("No Enough rooms available as you requested");
                    return false;
                }
                return true;
            }
        }

        ValidateReservation validator = new ValidateReservation();
        if(validator.validate()){
            reservedRooms += noOfRooms;
            availableRooms = totalRooms - reservedRooms;
            System.out.println("Reservation confirmed of " +  guestName +  " for " + noOfRooms + " Rooms" );
        } else {
            System.out.println("Reservation failed");
        }
    }


}
