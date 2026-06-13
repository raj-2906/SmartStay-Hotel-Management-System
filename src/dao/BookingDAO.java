package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import model.Booking;
import util.DBConnection;

public class BookingDAO {
	public void checkOut(int bookingId) {

	    try {

	        Connection con = DBConnection.getConnection();

	        String query =
	                "DELETE FROM bookings WHERE id=?";

	        PreparedStatement ps =
	                con.prepareStatement(query);

	        ps.setInt(1, bookingId);

	        ps.executeUpdate();

	        System.out.println("Customer Checked Out");

	    } catch(Exception e) {
	        e.printStackTrace();
	    }
	}

    public boolean bookRoom(Booking booking) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "INSERT INTO bookings(customer_id,room_id,checkin,checkout) VALUES(?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, booking.getCustomerId());
            ps.setInt(2, booking.getRoomId());
            ps.setString(3, booking.getCheckin());
            ps.setString(4, booking.getCheckout());

            int row = ps.executeUpdate();

            return row > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}