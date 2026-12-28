package JavaClassFundamentals.javaConstructors;

/*
 * Q4. Hotel Booking System
 * Create a HotelBooking class with guestName, roomType and nights.
 * Implement default, parameterized and copy constructors.
 */

class HotelBooking {
    String guestName;
    String roomType;
    int nights;

    HotelBooking() {
        guestName = "Not Specified";
        roomType = "Not Specified";
        nights = 0;
    }

    HotelBooking(String g, String r, int n) {
        guestName = g;
        roomType = r;
        nights = n;
    }

    HotelBooking(HotelBooking other) {
        this.guestName = other.guestName;
        this.roomType = other.roomType;
        this.nights = other.nights;
    }
}

public class HotelBookingSystem {
    public static void main(String[] args) {
        HotelBooking b1 = new HotelBooking();
        HotelBooking b2 = new HotelBooking("Adit", "A", 5);
        HotelBooking b3 = new HotelBooking(b1);
        HotelBooking b4 = new HotelBooking(b2);

        System.out.println("Guest Name 1 : " + b1.guestName);
        System.out.println("Room Type 1 : " + b1.roomType);
        System.out.println("No Of Nights 1 : " + b1.nights);

        System.out.println("Guest Name 2 : " + b2.guestName);
        System.out.println("Room Type 2 : " + b2.roomType);
        System.out.println("No Of Nights 2 : " + b2.nights);

        System.out.println("Guest Name 3 : " + b3.guestName);
        System.out.println("Room Type 3 : " + b3.roomType);
        System.out.println("No Of Nights 3 : " + b3.nights);

        System.out.println("Guest Name 4 : " + b4.guestName);
        System.out.println("Room Type 4 : " + b4.roomType);
        System.out.println("No Of Nights 4 : " + b4.nights);
    }
}