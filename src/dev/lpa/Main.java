package dev.lpa;

import java.util.ArrayList;

record Customer(String name, ArrayList<Double> transactions) {
    public Customer(String name, double initialDeposit) {
        this(name.toUpperCase(), new ArrayList<Double>(500));
        transactions.add(initialDeposit);
    }
}

public class Main {
    public static void main(String[] args) {
        Customer Bob = new Customer("Bob K",1000);
        System.out.println(Bob);

        Bank bank = new Bank("Chase");
        bank.addNewCustomer("Nancy Chum", 5000);
        System.out.println(bank);

        bank.addTransaction("Nancy Chum", -10.25);
        bank.addTransaction("Nancy Chum", -75.01);
        bank.printStatement("Nancy Chum");

        bank.addNewCustomer("Kipchirchir",25);
        bank.addTransaction("Kipchirchir", 100);
        bank.printStatement("Kipchirchir");
    }
}

class Bank{
    private String name;
    private ArrayList<Customer> customers = new ArrayList<>(5000);

    public Bank(String name) {
        this.name = name;
    }

    private Customer getCustomer(String customerName) {
        for(var customer : customers) {
            if(customer.name().equalsIgnoreCase(customerName)) {
                return customer;

            }
        }
        System.out.printf("Customer (%s) was not found %n", customerName);
        return null;
    }

    public void addNewCustomer(String customerName, double initialDeposit) {
        if(getCustomer(customerName) == null) {
            Customer customer = new Customer(customerName, initialDeposit);
            customers.add(customer);
            System.out.println("New Customer added:"+ customer);
        }
    }

    @Override
    public String toString() {
        return "Bank{" +
                "name='" + name + '\'' +
                ", customers=" + customers +
                '}';
    }

    public void addTransaction(String name, double transactionAmount) {
        Customer customer = getCustomer(name);
        if(customer != null ) {
            customer.transactions().add(transactionAmount);
        }
    }

    public void printStatement(String customerName) {
        Customer customer = getCustomer(customerName);
        if (customer == null) {
            return ;
        }

        System.out.println("-".repeat(30));
        System.out.println("Customer Name :"+ customer.name());
        System.out.println("Transactions :");
        for(double d : customer.transactions()) {
            System.out.printf("Ksh%10.2f (%s)%n",d,d < 0 ? "debit": "credit");
        }
    }
}
