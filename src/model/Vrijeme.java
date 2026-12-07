package model;

import java.time.LocalDateTime;

public class Vrijeme {
    public static void main(String[] args) {
        // CTRL + SPACE dovršavanje naziva naredbe koju započnem pisati
        LocalDateTime dt = LocalDateTime.now();
        System.out.println("Dan: ");
        System.out.println("Mjesec: ");
        System.out.println("Sat: " + dt.getHour());
        System.out.println("Trenutno vrijeme: " + dt);

    }

}
