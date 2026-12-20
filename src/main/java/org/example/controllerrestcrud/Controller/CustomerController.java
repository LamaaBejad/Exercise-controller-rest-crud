package org.example.controllerrestcrud.Controller;

import org.example.controllerrestcrud.ApiResponse.APIResponse1;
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
    public APIResponse1 addCustomer(@RequestBody Customer customer) {
        customers.add(customer);
        return new APIResponse1("customer added");
    }

    @PutMapping("/update/{id}")
    public APIResponse1 updateCustomer(@PathVariable int id, @RequestBody Customer customer) {
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getId() == id) {
                customers.set(i, customer);
                return new APIResponse1("customer updated");
            }
        }
        return new APIResponse1("customer not found");
    }

    @DeleteMapping("/delete/{id}")
    public APIResponse1 deleteCustomer(@PathVariable int id) {
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getId() == id) {
                customers.remove(i);
                return new APIResponse1("customer deleted");
            }
        }
        return new APIResponse1("customer not found");
    }

    @PutMapping("/deposit/{id}/{amount}")
    public APIResponse1 deposit(@PathVariable int id, @PathVariable double amount) {
        if (amount <= 0) {
            return new APIResponse1("amount must be greater than 0");
        }
        for (Customer customer : customers) {
            if (customer.getId() == id) {
                customer.setBalance(customer.getBalance() + amount);
                return new APIResponse1("deposit done, new balance: " + customer.getBalance());
            }
        }
        return new APIResponse1("customer not found");
    }

    @PutMapping("/withdraw/{id}/{amount}")
    public APIResponse1 withdraw(@PathVariable int id, @PathVariable double amount) {
        if (amount <= 0) {
            return new APIResponse1("amount must be greater than 0");
        }
        for (Customer customer : customers) {
            if (customer.getId() == id) {
                if (amount > customer.getBalance()) {
                    return new APIResponse1("insufficient balance");
                }
                customer.setBalance(customer.getBalance() - amount);
                return new APIResponse1("withdraw done, new balance: " + customer.getBalance());
            }
        }
        return new APIResponse1("customer not found");
    }

}