import java.util.Scanner;

public class main { 
    public static void main(String[] args) {
    
        Scanner scanner = new Scanner(System.in);
        
        String name;
        int age; 
        boolean isStudent;

        System.out.print("Enter your name: ");
        name = scanner.nextLine();

        System.out.print("Enter your age: ");
        age = scanner.nextInt();

        System.out.print("Are you a student? (true/false): ");
        isStudent = scanner.nextBoolean();

        // group 1

        if (name.isEmpty()) {
            System.out.println("you didnt enter your name.");
        return;
        } 
        else {
            System.out.println("Hello, " + name + "!");

        }            
        

        // group 2

        if (age >= 18) {
            System.out.println("You are an adult.");
        } 
        else if (age < 0) {
            System.out.println("you havent born yet.");
            
        }
        else if (age ==0) {
            System.out.println("you are a baby.");
            
        }
        else {
            System.out.println("You are a child.");
        }

        // group 3

        if (isStudent) {
            System.out.println("You are a student.");
        } else {
            System.out.println("You are not a student.");
            
        }


        scanner.close();

    }
}