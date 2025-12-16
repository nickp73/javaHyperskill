package calculator;

public class Main {
    public static void main(String[] args) {
        // Assume these are the variables you have defined
        double bubblegumPrice = 202;
        double toffeePrice = 118;
        double iceCreamPrice = 2250;
        double milkChocolatePrice = 1680;
        double doughnutPrice = 1075;
        double pancakePrice = 80;
        double income = bubblegumPrice+toffeePrice+iceCreamPrice+milkChocolatePrice+doughnutPrice+pancakePrice;

        // Using printf for aligned output:
        System.out.println("--- Earned amount ---");
        // %-15s: Left-justifies the string in a 15-character wide field
        // %s: Prints the literal string "$"
        // %.2f: Prints the double/float with exactly 2 decimal places
        // %n: Adds a newline

        System.out.printf("%-15s %s%.2f%n", "Bubblegum:", "$", bubblegumPrice);
        System.out.printf("%-15s %s%.2f%n", "Toffee:", "$", toffeePrice);
        System.out.printf("%-15s %s%.2f%n", "Ice cream:", "$", iceCreamPrice);
        System.out.printf("%-15s %s%.2f%n", "Milk chocolate:", "$", milkChocolatePrice);
        System.out.printf("%-15s %s%.2f%n", "Doughnut:", "$", doughnutPrice);
        System.out.printf("%-15s %s%.2f%n", "Pancake:", "$", pancakePrice);
        System.out.println("--------------------");
        System.out.printf("%-15s %s%.2f%n", "Income:", "$", income);
    }
}