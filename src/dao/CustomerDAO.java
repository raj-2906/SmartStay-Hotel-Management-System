package dao;
import java.sql.Statement;
import java.sql.ResultSet;

import java.sql.Connection;
import java.sql.PreparedStatement;

import model.Customer;
import util.DBConnection;

public class CustomerDAO {
	public void viewCustomers() {

	    try {

	        Connection con = DBConnection.getConnection();

	        String query = "SELECT * FROM customers";

	        Statement st = con.createStatement();

	        ResultSet rs = st.executeQuery(query);

	        while(rs.next()) {

	            System.out.println(
	                rs.getInt("id")+" | "+
	                rs.getString("name")+" | "+
	                rs.getString("phone")+" | "+
	                rs.getString("email"));
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }
	}

    public boolean addCustomer(Customer customer) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "INSERT INTO customers(name,phone,email) VALUES(?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, customer.getName());
            ps.setString(2, customer.getPhone());
            ps.setString(3, customer.getEmail());

            int row = ps.executeUpdate();

            return row > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}