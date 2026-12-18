package org.example.controllerrestcrud.Controller;

import org.example.controllerrestcrud.Model.Customer;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/customer")
public class CustomerController {

    ArrayList<Customer> customers = new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<Customer> getCustomers() {
        return customers;
    }

    @PostMapping("/add")
    public String addCustomer(@RequestBody Customer customer) {
        customers.add(customer);
        return "customer added";
    }

    @PutMapping("/update/{id}")
    public String updateCustomer(@PathVariable int id, @RequestBody Customer customer) {
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getId() == id) {
                customers.set(i, customer);
                return "customer updated";
            }
        }
        return "customer not found";
    }

    @DeleteMapping("/delete/{id}")
    public String deleteCustomer(@PathVariable int id) {
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getId() == id) {
                customers.remove(i);
                return "customer deleted";
            }
        }
        return "customer not found";
    }

    @PutMapping("/deposit/{id}/{amount}")
    public String deposit(@PathVariable int id, @PathVariable double amount) {
        if (amount <= 0) {
            return "amount must be greater than 0";
        }
        for (Customer customer : customers) {
            if (customer.getId() == id) {
                customer.setBalance(customer.getBalance() + amount);
                return "deposit done, new balance: " + customer.getBalance();
            }
        }
        return "customer not found";
    }

    @PutMapping("/withdraw/{id}/{amount}")
    public String withdraw(@PathVariable int id, @PathVariable double amount) {
        if (amount <= 0) {
            return "amount must be greater than 0";
        }
        for (Customer customer : customers) {
            if (customer.getId() == id) {
                if (amount > customer.getBalance()) {
                    return "insufficient balance";
                }
                customer.setBalance(customer.getBalance() - amount);
                return "withdraw done, new balance: " + customer.getBalance();
            }
        }
        return "customer not found";
    }
}