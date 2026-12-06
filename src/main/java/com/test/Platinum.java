package com.test;

public class Platinum implements Booking {

	public Platinum() {
		System.out.println("Platinum constructor>>");
	}

	@Override
	public boolean getBookingSeat(double amt) {
		System.out.println("Platinum Seat Selected");
		return true;
	}

}
