import java.util.Scanner;

public class application{


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name, email, password, phone;
        int age;

        System.out.println("===== Welcome to Registration Application =====");

        // Name input
        System.out.print("Enter your Name: ");
        name = sc.nextLine();

        // Age input
        System.out.print("Enter your Age: ");
        age = sc.nextInt();
        sc.nextLine(); // consume newline

        if (age < 18) {
            System.out.println("You must be 18+ to register.");
            return;
        }
    

        // Email input
        System.out.print("Enter your Email: ");
        email = sc.nextLine();

        if (!email.contains("@") || !email.contains(".")) {
            System.out.println(" Invalid Email Format!");
            return;
        }

        // Phone input
        System.out.print("Enter your Phone Number: ");
        phone = sc.nextLine();

        if (phone.length() != 10) {
            System.out.println(" Phone number must be 10 digits.");
            return;
        }

        // Password input
        System.out.print("Create Password: ");
        password = sc.nextLine();

        if (password.length() < 6) {
            System.out.println(" Password must be at least 6 characters.");
            return;
        }

        // Registration Success
        System.out.println("\n✅ Registration Successful!");
        System.out.println("===== User Details =====");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
    }
        


}