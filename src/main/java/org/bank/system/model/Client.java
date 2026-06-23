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

//    public String getAccountNumber() {
//        return accountNumber;
//    }
//
//    public void setAccountNumber(String accountNumber) {
//        this.accountNumber = accountNumber;
//    }
//
//    public int getPinCode() {
//        return pinCode;
//    }
//
//    public void setPinCode(int pinCode) {
//        this.pinCode = pinCode;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public String getPhone() {
//        return phone;
//    }
//
//    public void setPhone(String phone) {
//        this.phone = phone;
//    }
//
//    public double getAccountBalance() {
//        return accountBalance;
//    }
//
//    public void setAccountBalance(double accountBalance) {
//        this.accountBalance = accountBalance;
//    }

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
