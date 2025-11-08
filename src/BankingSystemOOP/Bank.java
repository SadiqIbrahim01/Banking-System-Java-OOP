package BankingSystemOOP;

import java.io.Serializable;
import java.util.ArrayList;

public class Bank implements Serializable {
    private ArrayList<Customer> customers;

    public Bank() {
        customers = new ArrayList<>();
    }

    public ArrayList<Customer> getCustomers() {
        return customers;
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
        System.out.println("Customer added successfully");
    }

    public void findCustomerById(int id) {
        if(customers.isEmpty()) {
            System.out.println("No customers in bank");
            return;
        }
        for (Customer customer : customers) {
            if(customer.getId() == id) {
                System.out.println(customer);
                return;
            }
        }
        System.out.println("Customer not found");
    }

    public void displayAllCustomers() {
        if (customers.isEmpty()) {
            System.out.println("No customers in bank");
        } else  {
            for (Customer customer : customers) {
                System.out.println(customer.toString());
            }
        }
    }
}
