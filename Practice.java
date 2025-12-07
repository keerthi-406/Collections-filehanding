import java.io.*;
import java.util.*;

public class ExceptionPractice {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. ArithmeticException
        try {
            System.out.println("Enter two numbers for division:");
            int a = sc.nextInt();
            int b = sc.nextInt();
            int result = a / b;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero!");
        }

        // 2. ArrayIndexOutOfBoundsException
        try {
            int[] arr = {10, 20, 30, 40, 50};
            System.out.println("Enter an array index (0 to 4):");
            int index = sc.nextInt();
            System.out.println("Value: " + arr[index]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Invalid array index!");
        }

        // 3. NumberFormatException
        sc.nextLine(); // clear buffer
        try {
            System.out.println("Enter a number (string to integer):");
            String s = sc.nextLine();
            int num = Integer.parseInt(s);
            System.out.println("Converted number: " + num);
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter digits only!");
        }

        // 4. NullPointerException
        try {
            String str = null;
            System.out.println(str.length());
        } catch (NullPointerException e) {
            System.out.println("Error: Cannot access length of null!");
        }

        // 5. InputMismatchException
        try {
            System.out.println("Enter an integer:");
            int n = sc.nextInt();
            System.out.println("You entered: " + n);
        } catch (InputMismatchException e) {
            System.out.println("Error: You must enter only integers!");
            sc.nextLine(); // clear invalid input
        }

        // 6. FileNotFoundException
        try {
            System.out.println("Enter filename to read:");
            sc.nextLine();
            String filename = sc.nextLine();
            BufferedReader br = new BufferedReader(new FileReader(filename));
            System.out.println("File opened successfully!");
            br.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found!");
        } catch (IOException e) {
            System.out.println("Error while reading the file!");
        }

        // 7. IOException
        try {
            System.out.println("Writing to file output.txt...");
            FileWriter fw = new FileWriter("output.txt");
            fw.write("Hello, this is a test file.");
            fw.close();
            System.out.println("File written successfully!");
        } catch (IOException e) {
            System.out.println("Error: Unable to write to file!");
        }

        // 8. ClassNotFoundException
        try {
            System.out.println("Enter a class name (e.g., java.util.Scanner):");
            String cls = sc.nextLine();
            Class.forName(cls);
            System.out.println("Class found successfully!");
        } catch (ClassNotFoundException e) {
            System.out.println("Error: Class not found!");
        }

        // 9. Custom Exception Example
        try {
            System.out.println("Enter age:");
            int age = sc.nextInt();
            if (age < 18) {
                throw new AgeException("Age must be 18 or above!");
            }
            System.out.println("Age accepted!");
        } catch (AgeException e) {
            System.out.println("Custom Error: " + e.getMessage());
        }

        System.out.println("\nAll exceptions handled successfully!");
    }
}

// Custom Exception
class AgeException extends Exception {
    public AgeException(String message) {
        super(message);
    }
}

}