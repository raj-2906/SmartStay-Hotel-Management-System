package main;

import dao.CustomerDAO;
import model.Customer;

public class CustomerTest {

    public static void main(String[] args) {

        Customer customer = new Customer();

        customer.setName("Raj");
        customer.setPhone("9939970601");
        customer.setEmail("raj@gmail.com");

        CustomerDAO dao = new CustomerDAO();

        if (dao.addCustomer(customer)) {
            System.out.println("Customer Added Successfully");
        } else {
            System.out.println("Failed");
        }
    }
}