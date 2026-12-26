package slotsmith;

public class Booking {
    private String bookingId;
    private Member member;
    private Lesson lesson;
    private String status;
    private String review;
    private int rating;

    public Booking(String bookingId, Member member, Lesson lesson) {
        this.bookingId = bookingId;
        this.member = member;
        this.lesson = lesson;
        this.status = "booked";
        this.review = "";
        this.rating = 0;
    }

    public void attend(String review, int rating) {
        this.status = "attended";
        this.review = review;
        this.rating = rating;
    }

    public void cancel() { this.status = "cancelled"; }
    public void change(Lesson newLesson) {
        this.lesson = newLesson;
        this.status = "changed";
    }

    public String getBookingId() { return bookingId; }
    public Member getMember() { return member; }
    public Lesson getLesson() { return lesson; }
    public String getStatus() { return status; }
    public String getReview() { return review; }
    public int getRating() { return rating; }
    public void setStatus(String status) { this.status = status; }

    public String toString() {
        return "Booking ID: " + bookingId + " | Member: " + member.getName() +
                " | Lesson: " + lesson.getExerciseType() + " (" + lesson.getDay() +
                " " + lesson.getTimeSlot() + ") | Status: " + status;
    }
}