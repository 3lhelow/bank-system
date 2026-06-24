package org.bank.system.model;

public class Client {

    public String accountNumber;
    public int pinCode;
    public String name;
    public String phone;
    public double accountBalance;

    public Client() {}

    public Client(String accountNumber, int pinCode, String name, String phone, double accountBalance) {
        this.accountNumber = accountNumber;
        this.pinCode = pinCode;
        this.name = name;
        this.phone = phone;
        this.accountBalance = accountBalance;
    }

    @Override
    public String toString() {
        return "Client{" +
                "accountNumber='" + accountNumber + '\'' +
                ", pinCode=" + pinCode +
                ", name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                ", accountBalance=" + accountBalance +
                '}';
    }

}
