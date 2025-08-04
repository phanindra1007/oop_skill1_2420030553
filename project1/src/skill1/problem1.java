package skill1;
import java.util.*;
public class problem1 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your age: ");
        byte age = scanner.nextByte();

        System.out.print("Enter the current year: ");
        short year = scanner.nextShort();

        System.out.print("Enter population of your country: ");
        int population = scanner.nextInt();

        System.out.print("Enter distance to the Moon (in kilometers): ");
        long distanceToMoon = scanner.nextLong();

        System.out.print("Enter the value of Pi: ");
        float pi = scanner.nextFloat();

        System.out.print("Enter the acceleration due to gravity (m/s^2): ");
        double gravity = scanner.nextDouble();

        System.out.print("Enter your grade (A/B/C/D): ");
        char grade = scanner.next().charAt(0);

        System.out.print("Is Java fun to learn? (true/false): ");
        boolean isJavaFun = scanner.nextBoolean();

        System.out.println("\n--- Collected Data ---");
        System.out.println("Age: " + age);
        System.out.println("Current Year: " + year);
        System.out.println("Population: " + population);
        System.out.println("Distance to Moon: " + distanceToMoon + " km");
        System.out.println("Value of Pi: " + pi);
        System.out.println("Gravity: " + gravity + " m/s^2");
        System.out.println("Grade: " + grade);
        System.out.println("Is Java Fun?: " + isJavaFun);
	}

}
