import java.util.Scanner;

class TimeConverter {
    public void convertSeconds(long totalSeconds) {
    
        final int SECONDS_IN_DAY = 86400;
        final int SECONDS_IN_HOUR = 3600;
        final int SECONDS_IN_MINUTE = 60;

        long days = totalSeconds / SECONDS_IN_DAY;
        long remainingAfterDays = totalSeconds % SECONDS_IN_DAY;

        long hours = remainingAfterDays / SECONDS_IN_HOUR;
        long remainingAfterHours = remainingAfterDays % SECONDS_IN_HOUR;

        long minutes = remainingAfterHours / SECONDS_IN_MINUTE;
        long seconds = remainingAfterHours % SECONDS_IN_MINUTE;

        System.out.println(days + " Day(s) " + hours + " Hour(s) " + 
                           minutes + " Minute(s) " + seconds + " Second(s)");
    }
}


public class Problem8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of seconds: ");
        String input = sc.nextLine();

        try {
            long totalSeconds = Long.parseLong(input);
            TimeConverter converter = new TimeConverter();
            converter.convertSeconds(totalSeconds);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid numeric string.");
        }
        sc.close();
    }
}