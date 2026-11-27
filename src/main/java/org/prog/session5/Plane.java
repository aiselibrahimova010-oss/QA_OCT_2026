package org.prog.session5;

public class Plane {

    String fligthId = "TurkishAirline #29";

    int maxSeats = 38;
    int takenSeats = 20;

    public void percentTakenSeats() {
        double percent = (double) takenSeats*100/maxSeats;

        System.out.println(fligthId + " has " + (Math.round(percent))+ " percent taken seats ");

        }

    public static void main(String[]args) {

        Plane plane = new Plane();
        plane.percentTakenSeats();

    }




    }


