package javaClassAndObject.Level_2;

/*
 * Question 4: Model a Movie Ticket Booking System
 * Create a MovieTicket class with movieName, seatNumber and price.
 * Add methods to book a ticket and display ticket details.
 * Hint: Assign a seat number and update the ticket price during booking.
 */

class MovieTicket {

    String movieName;
    int seatNumber;
    double price;

    void bookTicket(int seat, double ticketPrice) {
        seatNumber = seat;
        price = ticketPrice;
        System.out.println("Ticket Booked Successfully!");
    }

    void displayDetails() {
        System.out.println("Movie Name: " + movieName);
        System.out.println("Seat Number: " + seatNumber);
        System.out.println("Ticket Price: " + price);
    }
}

public class MovieTicketBooking {

    public static void main(String[] args) {

        // Create a MovieTicket object.
        MovieTicket ticket1 = new MovieTicket();

        // Assign the movie name.
        ticket1.movieName = "Interstellar";

        // Book a ticket with seat number and price.
        ticket1.bookTicket(15, 250.0);

        // Display the ticket details.
        ticket1.displayDetails();
    }
}