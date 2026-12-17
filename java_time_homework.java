import java.time.*;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

/**
 * Demonstrates the main features of the Java Time API.
 * Includes LocalDate, LocalTime, Period, Duration,
 * ZonedDateTime and ZoneId.
 */
public class java_time_homework {

    /**
     * Main method that runs all 10 examples.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // 1. Print today's date
        System.out.println("1. Today's date:");
        LocalDate today = LocalDate.now();
        System.out.println(today);


        // 2. Parse a string into LocalDate
        System.out.println("\n2. Parse date:");
        String dateString = "2025-12-31";
        LocalDate parsedDate = LocalDate.parse(dateString);
        System.out.println(parsedDate);


        // 3. Calculate age using Period.between()
        System.out.println("\n3. Calculate your age:");
        System.out.print("Enter your birthdate (yyyy-MM-dd): ");

        String birthString = scanner.nextLine();
        LocalDate birthDate = LocalDate.parse(birthString);

        Period age = Period.between(birthDate, LocalDate.now());

        System.out.println("Your age: " + age.getYears() + " years");


        // 4. Add 100 days to an entered date
        System.out.println("\n4. Add 100 days:");
        System.out.print("Enter a date (yyyy-MM-dd): ");

        String inputDate = scanner.nextLine();
        LocalDate date = LocalDate.parse(inputDate);

        LocalDate newDate = date.plusDays(100);

        System.out.println("New date: " + newDate);


        // 5. Print current system time
        System.out.println("\n5. Current system time:");
        LocalTime currentTime = LocalTime.now();
        System.out.println(currentTime);


        // 6. Print current time in different time zones
        System.out.println("\n6. Current time in different cities:");

        ZonedDateTime tokyoTime =
                ZonedDateTime.now(ZoneId.of("Asia/Tokyo"));

        ZonedDateTime newYorkTime =
                ZonedDateTime.now(ZoneId.of("America/New_York"));

        ZonedDateTime yerevanTime =
                ZonedDateTime.now(ZoneId.of("Asia/Yerevan"));

        System.out.println("Tokyo: " + tokyoTime);
        System.out.println("New York: " + newYorkTime);
        System.out.println("Yerevan: " + yerevanTime);


        // 7. Convert a meeting time to London and Los Angeles
        System.out.println("\n7. Meeting time conversion:");

        LocalDateTime meetingDateTime =
                LocalDateTime.of(2025, 7, 26, 14, 0);

        ZonedDateTime yerevanMeeting =
                meetingDateTime.atZone(ZoneId.of("Asia/Yerevan"));

        ZonedDateTime londonMeeting =
                yerevanMeeting.withZoneSameInstant(
                        ZoneId.of("Europe/London"));

        ZonedDateTime losAngelesMeeting =
                yerevanMeeting.withZoneSameInstant(
                        ZoneId.of("America/Los_Angeles"));

        System.out.println("Yerevan: " + yerevanMeeting);
        System.out.println("London: " + londonMeeting);
        System.out.println("Los Angeles: " + losAngelesMeeting);


        // 8. Calculate time difference using Duration.between()
        System.out.println("\n8. Time difference:");

        LocalTime time1 = LocalTime.of(8, 0);
        LocalTime time2 = LocalTime.of(15, 45);

        Duration difference = Duration.between(time1, time2);

        System.out.println("From: " + time1);
        System.out.println("To: " + time2);
        System.out.println("Difference: "
                + difference.toHours() + " hours and "
                + difference.toMinutesPart() + " minutes");


        // 9. Check whether a date is Saturday or Sunday
        System.out.println("\n9. Check the day of the week:");
        System.out.print("Enter a date (yyyy-MM-dd): ");

        String weekendString = scanner.nextLine();
        LocalDate weekendDate = LocalDate.parse(weekendString);

        DayOfWeek day = weekendDate.getDayOfWeek();

        if (day == DayOfWeek.SATURDAY) {
            System.out.println("It is Saturday.");
        } else if (day == DayOfWeek.SUNDAY) {
            System.out.println("It is Sunday.");
        } else {
            System.out.println("It is not Saturday or Sunday.");
        }


        // 10. Print all available time zone IDs
        System.out.println("\n10. Available time zone IDs:");

        Set<String> zoneIds = new TreeSet<>(
                ZoneId.getAvailableZoneIds()
        );

        for (String zoneId : zoneIds) {
            System.out.println(zoneId);
        }

        scanner.close();
    }
}
