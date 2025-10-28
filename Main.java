package calculator;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        int bubblegum = 202;
        int toffee = 118;
        int iceCream = 2250;
        int milkChocolate = 1680;
        int doughnut = 1075;
        int pancake = 80;

        int income = bubblegum + toffee + iceCream + milkChocolate + doughnut + pancake;

        System.out.println("Earned amount:");
        System.out.printf("""
                Bubblegum: $%d
                Toffee: $%d
                Ice cream: $%d
                """, bubblegum, toffee, iceCream);
        System.out.printf("""
                Milk chocolate: $%d
                Doughnut: $%d
                Pancake: $%d
                """, milkChocolate, doughnut, pancake);
        System.out.println("\n" + "Income: $" + income);

        Scanner scanner = new Scanner(System.in);

        System.out.println("Staff expenses: ");
        int inputStaffExpenses = scanner.nextInt();

        System.out.println("Other expenses: ");
        int inputOtherExpenses = scanner.nextInt();

        int netIncome = income - (inputStaffExpenses + inputOtherExpenses);
        System.out.println("Net income: $" + netIncome);
    }
}