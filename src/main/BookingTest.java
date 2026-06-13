package main;

import dao.BookingDAO;
import model.Booking;

public class BookingTest {

    public static void main(String[] args) {

        Booking booking = new Booking();

        booking.setCustomerId(1);
        booking.setRoomId(1);
        booking.setCheckin("2026-06-14");
        booking.setCheckout("2026-06-16");

        BookingDAO dao = new BookingDAO();

        if (dao.bookRoom(booking)) {
            System.out.println("Room Booked Successfully");
        } else {
            System.out.println("Booking Failed");
        }
    }
}