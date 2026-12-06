package com.test;

public class Silver implements Booking {

	public Silver() {
		System.out.println("Silver constructor>>");
	}

	@Override
	public boolean getBookingSeat(double amt) {
		System.out.println("Silver Seat Selected");
		return true;
	}

}
