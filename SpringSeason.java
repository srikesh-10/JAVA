public class SpringSeason {
    public static void main(String[] args) {
        
        if (args.length != 2) {
            System.out.println("Please provide two arguments: month and day.");
            return;
        }

        
        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);

       
        if ((month == 3 && day >= 20) || // March 20 or later
            (month > 3 && month < 6) || // April and May
            (month == 6 && day <= 20)) { // June 20 or earlier
            System.out.println("Its a Spring Season");
        } else {
            System.out.println("Not a Spring Season");
        }
    }
}
