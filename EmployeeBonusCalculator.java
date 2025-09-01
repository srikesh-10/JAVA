import java.util.Scanner;

public class EmployeeBonusCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your salary: ");
        double salary = scanner.nextDouble();

        System.out.print("Enter your years of service: ");
        int yearsOfService = scanner.nextInt();

        if (yearsOfService > 5) {
            double bonus = salary * 0.05;
			double TotSal = salary + bonus;
            System.out.println("Congratulations! You are eligible for a bonus of: $" + bonus);
            System.out.println("Your Total Salary with Bonus is : $" + TotSal);
        } 
		else {
		System.out.println("Sorry, you are not eligible for a bonus.");}
        
        scanner.close();
    }
}
