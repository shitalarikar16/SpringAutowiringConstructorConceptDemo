package com.test;

//Target class
public class BookingService {

	public Booking booking; // target class variable
//constructor
	public BookingService() {
		System.out.println("Default constructor");
		//System.out.println("Testing Jenkins Build 5");
		System.out.println("Learning CI/CD with Jenkins");
	}

	public BookingService(Booking booking) {
		System.out.println("BookingServce Parameterized constructor>>");
		this.booking = booking;
	}

	// target class setter method
	/*public void setBooking(Booking booking) {
		this.booking = booking;
	}*/

	public void getBooking(double amount) { // amount is 400
		boolean status = booking.getBookingSeat(amount);
		if (status) {
			System.out.println("Booking confirmed");
		} else {
			System.out.println("Booking not confirmed");
		}
	}
}
