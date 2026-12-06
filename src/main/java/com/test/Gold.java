package com.test;

public class Gold implements Booking {

	public Gold() {
		System.out.println("Gold Constructor>>");
	}

	@Override
	public boolean getBookingSeat(double amt) {
		System.out.println("Gold Seat Selected");
		return true;
	}

}
