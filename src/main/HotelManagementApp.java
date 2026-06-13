package main;

import dao.RoomDAO;
import model.Room;

public class HotelManagementApp {

    public static void main(String[] args) {

        RoomDAO dao = new RoomDAO();

        Room room = new Room();

        room.setRoomNo("101");
        room.setRoomType("Deluxe");
        room.setPrice(2500);
        room.setStatus("Available");
        room.setFacilities("AC, WiFi, TV");

        if (dao.addRoom(room)) {
            System.out.println("Room Added Successfully");
        } else {
            System.out.println("Failed To Add Room");
        }

        System.out.println("\n===== ALL ROOMS =====");

        dao.viewRooms();
    }
}