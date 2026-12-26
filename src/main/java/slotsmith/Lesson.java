package slotsmith;

import java.util.ArrayList;
import java.util.List;

public class Lesson {
    private String lessonId;
    private String exerciseType;
    private String day;
    private String timeSlot;
    private double price;
    private int capacity;
    private List<Member> bookedMembers;
    private int weekNumber;
    private int monthNumber;

    public Lesson(String lessonId, String exerciseType, String day,
                  String timeSlot, double price, int weekNumber, int monthNumber) {
        this.lessonId = lessonId;
        this.exerciseType = exerciseType;
        this.day = day;
        this.timeSlot = timeSlot;
        this.price = price;
        this.capacity = 4;
        this.bookedMembers = new ArrayList<>();
        this.weekNumber = weekNumber;
        this.monthNumber = monthNumber;
    }

    public boolean hasSpace() {
        return bookedMembers.size() < capacity;
    }

    public boolean addMember(Member member) {
        if (hasSpace() && !bookedMembers.contains(member)) {
            bookedMembers.add(member);
            return true;
        }
        return false;
    }

    public void removeMember(Member member) {
        bookedMembers.remove(member);
    }

    public int getBookedCount() {
        return bookedMembers.size();
    }

    public String getLessonId() { return lessonId; }
    public String getExerciseType() { return exerciseType; }
    public String getDay() { return day; }
    public String getTimeSlot() { return timeSlot; }
    public double getPrice() { return price; }
    public int getWeekNumber() { return weekNumber; }
    public int getMonthNumber() { return monthNumber; }
    public List<Member> getBookedMembers() { return bookedMembers; }
    public int getCapacity() { return capacity; }

    public String toString() {
        return "[" + lessonId + "] " + exerciseType + " | " + day +
                " | " + timeSlot + " | £" + price +
                " | Week " + weekNumber +
                " | Spaces: " + (capacity - bookedMembers.size()) + "/4";
    }
}