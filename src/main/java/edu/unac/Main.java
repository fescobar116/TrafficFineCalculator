package edu.unac;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        double amountToPay = TrafficFineCalculator.calculateAmountToPay("A", 3, false);
        System.out.println("Amount to be paid: 'A' category, paid in 3 days and course not taken -> " + amountToPay);
    }
}
