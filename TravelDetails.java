import java.util.Scanner;

public class TravelDetails {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter your starting city: ");
        String fromCity = scanner.nextLine();
        
        System.out.print("Enter the via city: ");
        String viaCity = scanner.nextLine();
        
        System.out.print("Enter your destination city: ");
        String toCity = scanner.nextLine();
        
        System.out.print("Enter distance from starting city to via city (in miles): ");
        double fromToVia = scanner.nextDouble();
        
        System.out.print("Enter distance from via city to destination city (in miles): ");
        double viaToFinalCity = scanner.nextDouble();
        
        System.out.print("Enter total time taken (in hours): ");
        double timeTaken = scanner.nextDouble();
        
        System.out.print("Enter the fee amount (INR): ");
        double fee = scanner.nextDouble();
        
        System.out.print("Enter discount percentage: ");
        double discountPercent = scanner.nextDouble();

        double totalDistance = fromToVia + viaToFinalCity;
        double avgSpeed = totalDistance / timeTaken;
        double discountedFee = fee - (fee * discountPercent / 100);
        

        System.out.println("Traveler: " + name);
        System.out.println("Route: " + fromCity + " -> " + viaCity + " -> " + toCity);
        System.out.println("Total Distance: " + totalDistance + " miles");
        System.out.println("Average Speed: " + avgSpeed + " miles/hour");
        System.out.println("Final Fee after discount: INR " + discountedFee);
        

        scanner.close();
    }
}
