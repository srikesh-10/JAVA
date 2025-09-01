import java.util.Scanner;

public class YoungestTallestFriend {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Amar's age: ");
        int age1 = scanner.nextInt();
        System.out.print("Enter Amar's height: ");
        int height1 = scanner.nextInt();
        System.out.print("Enter Akbar's age: ");
        int age2 = scanner.nextInt();
        System.out.print("Enter Akbar's height: ");
        int height2 = scanner.nextInt();
        System.out.print("Enter Anthony's age: ");
        int age3 = scanner.nextInt();
        System.out.print("Enter Anthony's height: ");
        int height3 = scanner.nextInt();
        int youngest = Math.min(age1, Math.min(age2, age3));
        int tallest = Math.max(height1, Math.max(height2, height3));
        System.out.println("The youngest friend's age: " + youngest);
        System.out.println("The tallest friend's height: " + tallest);
        scanner.close();
    }
}
