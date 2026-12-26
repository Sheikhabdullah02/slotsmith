package slotsmith;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class BookingSystem {
    private List<Member> members;
    private List<Booking> bookings;
    private Timetable timetable;
    private int bookingCounter;

    public BookingSystem() {
        this.timetable = new Timetable();
        this.bookings = new ArrayList<>();
        this.bookingCounter = 1;
        this.members = new ArrayList<>();
        initializeMembers();
        initializePreloadedData();
    }

    private void initializeMembers() {
        members.add(new Member("M001", "Alice Johnson",  "alice@example.com"));
        members.add(new Member("M002", "Bob Smith",      "bob@example.com"));
        members.add(new Member("M003", "Carol White",    "carol@example.com"));
        members.add(new Member("M004", "David Brown",    "david@example.com"));
        members.add(new Member("M005", "Emma Davis",     "emma@example.com"));
        members.add(new Member("M006", "Frank Wilson",   "frank@example.com"));
        members.add(new Member("M007", "Grace Lee",      "grace@example.com"));
        members.add(new Member("M008", "Harry Taylor",   "harry@example.com"));
        members.add(new Member("M009", "Isla Martin",    "isla@example.com"));
        members.add(new Member("M010", "Jack Harris",    "jack@example.com"));
    }

    private void initializePreloadedData() {
        // Pre-load 20 attended bookings with reviews to populate reports
        // Month 1 lessons (L001-L024), Month 2 lessons (L025-L048)

        String[][] preloaded = {
                // {memberId, lessonId, review, rating}
                {"M001", "L001", "Excellent yoga session, very relaxing", "5"},
                {"M002", "L001", "Good class, instructor was helpful", "4"},
                {"M003", "L002", "Loved the Zumba energy", "5"},
                {"M004", "L002", "Fun but a bit fast paced", "3"},
                {"M005", "L003", "Aquacise was gentle and enjoyable", "4"},
                {"M006", "L004", "Box Fit was intense and great", "5"},
                {"M007", "L004", "Very challenging, loved it", "4"},
                {"M008", "L005", "Body Blitz is tough but rewarding", "5"},
                {"M009", "L006", "Evening yoga was very calming", "4"},
                {"M010", "L007", "Great Zumba session on Saturday", "4"},
                {"M001", "L008", "Box Fit Saturday afternoon was amazing", "5"},
                {"M002", "L009", "Body Blitz evening was exhausting but fun", "3"},
                {"M003", "L010", "Aquacise Sunday morning was refreshing", "4"},
                {"M004", "L011", "Sunday afternoon yoga was relaxing", "5"},
                {"M005", "L012", "Evening Zumba was a great end to weekend", "4"},
                {"M006", "L013", "Saturday morning Box Fit - very motivating", "5"},
                {"M007", "L014", "Yoga afternoon class was peaceful", "4"},
                {"M008", "L015", "Aquacise evening was surprisingly good", "3"},
                {"M009", "L016", "Body Blitz Sunday morning was challenging", "4"},
                {"M010", "L017", "Zumba afternoon Sunday was a lot of fun", "5"}
        };

        for (String[] entry : preloaded) {
            Member member = findMember(entry[0]);
            Lesson lesson = timetable.getLessonById(entry[1]);
            if (member != null && lesson != null && lesson.hasSpace()) {
                lesson.addMember(member);
                String bookingId = "B" + String.format("%03d", bookingCounter++);
                Booking booking = new Booking(bookingId, member, lesson);
                booking.attend(entry[2], Integer.parseInt(entry[3]));
                bookings.add(booking);
            }
        }
    }

    public Member findMember(String memberId) {
        for (Member m : members)
            if (m.getMemberId().equalsIgnoreCase(memberId)) return m;
        return null;
    }

    public Booking findBooking(String bookingId) {
        for (Booking b : bookings)
            if (b.getBookingId().equalsIgnoreCase(bookingId)) return b;
        return null;
    }

    public Timetable getTimetable()    { return timetable; }
    public List<Member> getMembers()   { return members; }
    public List<Booking> getBookings() { return bookings; }

    public String bookLesson(String memberId, String lessonId) {
        Member member = findMember(memberId);
        if (member == null) return "Member not found.";

        Lesson lesson = timetable.getLessonById(lessonId);
        if (lesson == null) return "Lesson not found.";

        for (Booking b : bookings) {
            if (b.getMember() == member &&
                    b.getLesson() == lesson &&
                    !b.getStatus().equals("cancelled")) {
                return "Duplicate booking not allowed.";
            }
        }

        if (!lesson.hasSpace()) return "Lesson is full. Maximum 4 members allowed.";

        lesson.addMember(member);
        String bookingId = "B" + String.format("%03d", bookingCounter++);
        bookings.add(new Booking(bookingId, member, lesson));
        return "Booking successful! Your Booking ID: " + bookingId;
    }

    public String cancelBooking(String bookingId) {
        Booking booking = findBooking(bookingId);
        if (booking == null)                              return "Booking not found.";
        if (booking.getStatus().equals("cancelled"))     return "Booking is already cancelled.";
        if (booking.getStatus().equals("attended"))      return "Cannot cancel an already attended booking.";

        booking.getLesson().removeMember(booking.getMember());
        booking.cancel();
        return "Booking " + bookingId + " has been successfully cancelled.";
    }

    public String changeBooking(String bookingId, String newLessonId) {
        Booking booking = findBooking(bookingId);
        if (booking == null)                              return "Booking not found.";
        if (booking.getStatus().equals("cancelled"))     return "Cannot change a cancelled booking.";
        if (booking.getStatus().equals("attended"))      return "Cannot change an already attended booking.";

        Lesson newLesson = timetable.getLessonById(newLessonId);
        if (newLesson == null)      return "New lesson not found.";

        if (newLesson.getLessonId().equals(booking.getLesson().getLessonId()))
            return "You are already booked into this lesson.";
        if (!newLesson.hasSpace())  return "New lesson is full. Please select another lesson.";

        for (Booking b : bookings) {
            if (b.getMember() == booking.getMember() &&
                    b.getLesson() == newLesson &&
                    !b.getStatus().equals("cancelled")) {
                return "You are already booked into that lesson.";
            }
        }

        booking.getLesson().removeMember(booking.getMember());
        newLesson.addMember(booking.getMember());
        booking.change(newLesson);
        return "Booking changed successfully! Now booked into: " +
                newLesson.getExerciseType() + " on " +
                newLesson.getDay() + " " + newLesson.getTimeSlot() +
                " (Week " + newLesson.getWeekNumber() + ")";
    }

    public String attendLesson(String bookingId, String review, int rating) {
        Booking booking = findBooking(bookingId);
        if (booking == null)                              return "Booking not found.";
        if (booking.getStatus().equals("cancelled"))     return "Cannot attend a cancelled booking.";
        if (booking.getStatus().equals("attended"))      return "This lesson has already been attended.";
        if (rating < 1 || rating > 5)                    return "Rating must be between 1 and 5.";

        booking.attend(review, rating);
        return "Attendance recorded successfully! Thank you for your review and rating.";
    }

    public void printMonthlyLessonReport(int month) {
        System.out.println("\n============================================================");
        System.out.println("         MONTHLY LESSON REPORT — MONTH " + month);
        System.out.println("============================================================");
        System.out.printf("%-6s | %-10s | %-9s | %-9s | %-6s | %-8s | %s%n",
                "ID", "Exercise", "Day", "Time", "Week", "Attended", "Avg Rating");
        System.out.println("------------------------------------------------------------");

        List<Lesson> monthLessons = timetable.getLessonsByMonth(month);

        if (monthLessons.isEmpty()) {
            System.out.println("No lessons found for month " + month);
            return;
        }

        for (Lesson lesson : monthLessons) {
            int attendedCount = 0;
            int totalRating = 0;

            for (Booking b : bookings) {
                if (b.getLesson().getLessonId().equals(lesson.getLessonId()) &&
                        b.getStatus().equals("attended")) {
                    attendedCount++;
                    totalRating += b.getRating();
                }
            }

            double avgRating = attendedCount > 0 ? (double) totalRating / attendedCount : 0.0;
            System.out.printf("%-6s | %-10s | %-9s | %-9s | %-6d | %-8d | %.1f%n",
                    lesson.getLessonId(),
                    lesson.getExerciseType(),
                    lesson.getDay(),
                    lesson.getTimeSlot(),
                    lesson.getWeekNumber(),
                    attendedCount,
                    avgRating);
        }
        System.out.println("============================================================");
    }

    public void printChampionReport(int month) {
        System.out.println("\n============================================================");
        System.out.println("      MONTHLY CHAMPION EXERCISE REPORT — MONTH " + month);
        System.out.println("============================================================");

        Map<String, Double> incomeMap  = new TreeMap<>();
        Map<String, Integer> countMap  = new TreeMap<>();
        List<Lesson> monthLessons = timetable.getLessonsByMonth(month);

        for (Lesson lesson : monthLessons) {
            int attendedCount = 0;
            for (Booking b : bookings) {
                if (b.getLesson().getLessonId().equals(lesson.getLessonId()) &&
                        b.getStatus().equals("attended")) {
                    attendedCount++;
                }
            }
            double income = attendedCount * lesson.getPrice();
            incomeMap.merge(lesson.getExerciseType(), income, Double::sum);
            countMap.merge(lesson.getExerciseType(), attendedCount, Integer::sum);
        }

        String champion = "";
        double maxIncome = -1;

        System.out.printf("%-12s | %-15s | %s%n", "Exercise", "Total Attended", "Total Income");
        System.out.println("--------------------------------------------");

        for (Map.Entry<String, Double> entry : incomeMap.entrySet()) {
            System.out.printf("%-12s | %-15d | £%.2f%n",
                    entry.getKey(),
                    countMap.get(entry.getKey()),
                    entry.getValue());
            if (entry.getValue() > maxIncome) {
                maxIncome = entry.getValue();
                champion = entry.getKey();
            }
        }
        System.out.println("============================================================");
        if (maxIncome <= 0) {
            System.out.println("No attended lessons in month " + month + ", so there is no champion.");
            return;
        }
        System.out.println("CHAMPION: " + champion + " with total income of £" + String.format("%.2f", maxIncome));
        System.out.println("============================================================");
    }

    public void printMemberBookings(String memberId) {
        System.out.println("\n--- Bookings for Member " + memberId + " ---");
        boolean found = false;
        for (Booking b : bookings) {
            if (b.getMember().getMemberId().equalsIgnoreCase(memberId)) {
                System.out.println(b);
                found = true;
            }
        }
        if (!found) System.out.println("No bookings found for this member.");
    }

    public void registerMember(String memberId, String name, String email) {
        members.add(new Member(memberId, name, email));
    }
}