package main;

import dao.CustomerDAO;

public class VeiwCustomerTest {

    public static void main(String[] args) {

        CustomerDAO dao = new CustomerDAO();

        dao.viewCustomers();
    }
}