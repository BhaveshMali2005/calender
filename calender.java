import java.util.Calendar;
import java.util.Scanner;

public class calender {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter year: ");
        int year = sc.nextInt();

        System.out.print("Enter month (1-12): ");
        int month = sc.nextInt();

        Calendar cal = Calendar.getInstance();

        cal.set(year, month - 1, 1);

        int firstDay = cal.get(Calendar.DAY_OF_WEEK);
        int daysInMonth = cal.getActualMaximum(Calendar.DAY_OF_MONTH);

        String[] months = {
            "January", "February", "March", "April",
            "May", "June", "July", "August",
            "September", "October", "November", "December"
        };

        System.out.println("\n      " + months[month - 1] + " " + year);
        System.out.println("Sun Mon Tue Wed Thu Fri Sat");

        // Print spaces before the first day
        for (int i = 1; i < firstDay; i++) {
            System.out.print("    ");
        }

        // Print dates
        for (int day = 1; day <= daysInMonth; day++) {

            System.out.printf("%3d ", day);

            if ((day + firstDay - 1) % 7 == 0) {
                System.out.println();
            }
        }

        sc.close();
    }
}