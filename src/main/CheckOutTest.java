package main;

import dao.BookingDAO;

public class CheckOutTest {

    public static void main(String[] args) {

        BookingDAO dao = new BookingDAO();

        dao.checkOut(1);
    }
}