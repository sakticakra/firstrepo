import java.util.Scanner;

public class sakti {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double radius;
        double area;
        double circumference;
        double volume;

        System.out.print("enter the radius: ");
        radius = scanner.nextDouble();

        circumference = 2 * Math.PI * radius;
        area = Math.PI * Math.pow(radius, 2);
        volume = (4.0/3.0) * Math.PI * Math.pow(radius, 3);

        System.out.printf("the circumference is: %.1fcm\n ", circumference);
        System.out.printf("the area is: %.1fcm²\n ", area);
        System.out.printf("the volume is: %.1fcm³\n ", volume);



       scanner.close();

    }
}