
package com.example.electricity_bill_calculator;

public class App {

    public static double calculateBill(int units) {

        if (units < 0) {
            throw new IllegalArgumentException("Units cannot be negative");
        }

        double bill = 0;

        if (units <= 100) {
            bill = units * 2;
        } else if (units <= 200) {
            bill = (100 * 2) + ((units - 100) * 3);
        } else {
            bill = (100 * 2) + (100 * 3) + ((units - 200) * 5);
        }

        return bill;
    }

    public static void main(String[] args) {

        int units = 150;

        double bill = calculateBill(units);

        System.out.println("Electricity Bill Calculator");
        System.out.println("Units Consumed: " + units);
        System.out.println("Total Electricity Bill: Rs. " + bill);
    }
}
