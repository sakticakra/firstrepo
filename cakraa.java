import java.util.Scanner;

public class cakraa {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double principal;
        double rate;
        int timesCompounded;
        int years;
        double amount;

        System.out.print("Enter the principal amount:");
        principal = scanner.nextDouble();

        System.out.print("enter the intrest rate (as a %): ");
        rate = scanner.nextDouble() / 100;

        System.out.print("Enter the number of times compounded per year:");
        timesCompounded = scanner.nextInt();

        System.out.print("Enter the number of years:");
        years = scanner.nextInt();

        amount = principal * Math.pow((1 + rate / timesCompounded), timesCompounded * years);

        System.out.println("the amount after " + years + " years is: $" + amount);
     
        scanner.close();

    }
    
}
