package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import model.Room;
import util.DBConnection;

public class RoomDAO {

    public boolean addRoom(Room room) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "INSERT INTO rooms(room_no,room_type,price,status,facilities) VALUES(?,?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, room.getRoomNo());
            ps.setString(2, room.getRoomType());
            ps.setDouble(3, room.getPrice());
            ps.setString(4, room.getStatus());
            ps.setString(5, room.getFacilities());

            int row = ps.executeUpdate();

            return row > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public void viewRooms() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM rooms";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("room_no") + " | " +
                        rs.getString("room_type") + " | " +
                        rs.getDouble("price") + " | " +
                        rs.getString("status") 
                        );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void searchRoom(int roomId) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM rooms WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, roomId);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                System.out.println(
                        rs.getInt("id")+" | "+
                        rs.getString("room_no")+" | "+
                        rs.getString("room_type")+" | "+
                        rs.getDouble("price")+" | "+
                        rs.getString("status"));
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
    public void updateStatus(int roomId,String status) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "UPDATE rooms SET status=? WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1,status);
            ps.setInt(2,roomId);

            ps.executeUpdate();

            System.out.println("Status Updated");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}