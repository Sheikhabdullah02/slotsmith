package slotsmith;

import java.util.List;
import java.util.Scanner;

public class Main {
    static BookingSystem system = new BookingSystem();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("       Welcome to the leisure centre    ");
        System.out.println("========================================");

        boolean running = true;
        while (running) {
            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Book a lesson");
            System.out.println("2. Change / Cancel a booking");
            System.out.println("3. Attend a lesson");
            System.out.println("4. Monthly lesson report");
            System.out.println("5. Monthly champion report");
            System.out.println("6. View my bookings");
            System.out.println("7. View all members");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> bookLesson();
                case "2" -> changeOrCancelBooking();
                case "3" -> attendLesson();
                case "4" -> monthlyLessonReport();
                case "5" -> championReport();
                case "6" -> viewMyBookings();
                case "7" -> viewAllMembers();
                case "0" -> { System.out.println("Goodbye!"); running = false; }
                default  -> System.out.println(" Invalid option.");
            }
        }
    }

    static void bookLesson() {
        System.out.print("\nEnter your Member ID: ");
        String memberId = scanner.nextLine().trim();
        if (system.findMember(memberId) == null) {
            System.out.println(" Member not found."); return;
        }

        System.out.println("View timetable by:");
        System.out.println("1. Day (Saturday/Sunday)");
        System.out.println("2. Exercise type");
        System.out.print("Choose: ");
        String opt = scanner.nextLine().trim();

        List<Lesson> lessons;
        if (opt.equals("1")) {
            System.out.print("Enter day (Saturday/Sunday): ");
            String day = scanner.nextLine().trim();
            lessons = system.getTimetable().getLessonsByDay(day);
        } else {
            System.out.print("Enter exercise type (Yoga/Zumba/Aquacise/BoxFit/BodyBlitz): ");
            String type = scanner.nextLine().trim();
            lessons = system.getTimetable().getLessonsByExercise(type);
        }

        if (lessons.isEmpty()) { System.out.println("No lessons found."); return; }

        System.out.println("\nAvailable Lessons:");
        for (Lesson l : lessons) System.out.println(l);

        System.out.print("\nEnter Lesson ID to book: ");
        String lessonId = scanner.nextLine().trim();
        System.out.println(system.bookLesson(memberId, lessonId));
    }

    static void changeOrCancelBooking() {
        System.out.print("\nEnter your Member ID: ");
        String memberId = scanner.nextLine().trim();
        system.printMemberBookings(memberId);

        System.out.print("Enter Booking ID: ");
        String bookingId = scanner.nextLine().trim();
        Booking booking = system.findBooking(bookingId);
        if (booking == null || booking.getMember() != system.findMember(memberId)) {
            System.out.println("That is not one of your bookings."); return;
        }

        System.out.println("1. Change booking");
        System.out.println("2. Cancel booking");
        System.out.print("Choose: ");
        String opt = scanner.nextLine().trim();

        if (opt.equals("2")) {
            System.out.println(system.cancelBooking(bookingId));
        } else {
            System.out.println("\nAll Available Lessons:");
            for (Lesson l : system.getTimetable().getAllLessons()) System.out.println(l);
            System.out.print("Enter new Lesson ID: ");
            String newLessonId = scanner.nextLine().trim();
            System.out.println(system.changeBooking(bookingId, newLessonId));
        }
    }

    static void attendLesson() {
        System.out.print("\nEnter your Member ID: ");
        String memberId = scanner.nextLine().trim();
        system.printMemberBookings(memberId);

        System.out.print("Enter Booking ID to attend: ");
        String bookingId = scanner.nextLine().trim();
        Booking booking = system.findBooking(bookingId);
        if (booking == null || booking.getMember() != system.findMember(memberId)) {
            System.out.println("That is not one of your bookings."); return;
        }

        System.out.print("Write your review: ");
        String review = scanner.nextLine().trim();

        System.out.print("Enter rating (1-5): ");
        int rating;
        try { rating = Integer.parseInt(scanner.nextLine().trim()); }
        catch (Exception e) { System.out.println(" Invalid rating."); return; }

        System.out.println(system.attendLesson(bookingId, review, rating));
    }

    static void monthlyLessonReport() {
        System.out.print("\nEnter month number (1 or 2): ");
        try {
            int month = Integer.parseInt(scanner.nextLine().trim());
            system.printMonthlyLessonReport(month);
        } catch (Exception e) { System.out.println(" Invalid month."); }
    }

    static void championReport() {
        System.out.print("\nEnter month number (1 or 2): ");
        try {
            int month = Integer.parseInt(scanner.nextLine().trim());
            system.printChampionReport(month);
        } catch (Exception e) { System.out.println(" Invalid month."); }
    }

    static void viewMyBookings() {
        System.out.print("\nEnter your Member ID: ");
        String memberId = scanner.nextLine().trim();
        system.printMemberBookings(memberId);
    }

    static void viewAllMembers() {
        System.out.println("\n--- All Members ---");
        for (Member m : system.getMembers()) System.out.println(m);
    }
}