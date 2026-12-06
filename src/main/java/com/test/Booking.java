package com.test;

public interface Booking {

    public boolean getBookingSeat(double amt);

    default void bookingMessage() {
        System.out.println("Booking confirmed from Feature 1 and Feature 2");
    }
}