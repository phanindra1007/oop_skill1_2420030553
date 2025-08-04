package skill1;
import java.util.*;
public class problem2 {

	public static void main(String[] args) {
		 Scanner scanner = new Scanner(System.in);

	        System.out.print("Enter Roll Number: ");
	        long rollNumber = scanner.nextLong();
	        scanner.nextLine();

	        System.out.print("Enter Name: ");
	        String name = scanner.nextLine();

	        System.out.print("Enter Marks: ");
	        float marks = scanner.nextFloat();

	        System.out.print("Enter Gender (M/F): ");
	        char gender = scanner.next().charAt(0);

	        System.out.print("Pass or Fail? (true/false): ");
	        boolean passStatus = scanner.nextBoolean();

	        System.out.println("\n--- Student Summary Slip ---");
	        System.out.println("Roll Number : " + rollNumber);
	        System.out.println("Name        : " + name);
	        System.out.println("Marks       : " + marks);
	        System.out.println("Gender      : " + gender);
	        System.out.println("Pass Status : " + passStatus);
	}

}
