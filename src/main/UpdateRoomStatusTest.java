package main;

import dao.RoomDAO;

public class UpdateRoomStatusTest {

    public static void main(String[] args) {

        RoomDAO dao = new RoomDAO();

        dao.updateStatus(1, "Booked");
    }
}