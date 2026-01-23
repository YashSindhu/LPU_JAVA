package Exceptions;

class SeatUnavailableException extends Exception {
    SeatUnavailableException(String msg) {
        super(msg);
    }
}

class Flight {
    int availableSeats;

    Flight(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    void bookSeats(int requestedSeats) throws SeatUnavailableException {

        if (requestedSeats > availableSeats) {
            throw new SeatUnavailableException("Requested seats not available");
        }

        availableSeats = availableSeats - requestedSeats;
        System.out.println("Booking successful");
        System.out.println("Remaining seats: " + availableSeats);
    }
}

public class Main4 {
	 public static void main(String[] args) {

	        Flight flight = new Flight(50);

	        try {
	            flight.bookSeats(40);   
	        } catch (SeatUnavailableException e) {
	            System.out.println(e.getMessage());
	        }
	    }
}
