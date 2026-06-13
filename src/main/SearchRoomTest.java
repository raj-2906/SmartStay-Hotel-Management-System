package main;

import dao.RoomDAO;

public class SearchRoomTest {

    public static void main(String[] args) {

        RoomDAO dao = new RoomDAO();

        dao.searchRoom(1);
    }
}