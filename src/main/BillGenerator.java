package main;

public class BillGenerator {

    public static void main(String[] args) {

        double roomPrice = 2500;

        int days = 3;

        double total = roomPrice * days;

        double gst = total * 0.18;

        double finalBill = total + gst;

        System.out.println("===== HOTEL BILL =====");

        System.out.println("Room Charge : " + total);

        System.out.println("GST (18%) : " + gst);

        System.out.println("Final Amount : " + finalBill);
    }
}
