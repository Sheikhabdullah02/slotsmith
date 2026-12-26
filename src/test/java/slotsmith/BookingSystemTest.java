package slotsmith;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BookingSystemTest {
    private final BookingSystem system = new BookingSystem();

    private String book(String member, String lesson) {
        String reply = system.bookLesson(member, lesson);
        assertTrue(reply.startsWith("Booking successful"), reply);
        return reply.substring(reply.lastIndexOf(' ') + 1);
    }

    private int people(String lesson) {
        return system.getTimetable().getLessonById(lesson).getBookedCount();
    }

    @Test
    void bookingTakesAPlace() {
        book("M001", "L030");
        assertEquals(1, people("L030"));
    }

    @Test
    void sameLessonCannotBeBookedTwiceEvenInLowerCase() {
        book("M001", "L030");
        assertEquals("Duplicate booking not allowed.", system.bookLesson("m001", "l030"));
        assertEquals(1, people("L030"));
    }

    @Test
    void fifthPersonIsRefused() {
        for (String m : new String[]{"M001", "M002", "M003", "M004"}) book(m, "L030");
        assertTrue(system.bookLesson("M005", "L030").startsWith("Lesson is full"));
    }

    @Test
    void cancellingFreesThePlaceAndAllowsRebooking() {
        String id = book("M001", "L030");
        system.cancelBooking(id);
        assertEquals(0, people("L030"));
        book("M001", "L030");
    }

    @Test
    void changingMovesThePlace() {
        String id = book("M001", "L030");
        assertTrue(system.changeBooking(id, "l031").startsWith("Booking changed"));
        assertEquals(0, people("L030"));
        assertEquals(1, people("L031"));
    }

    @Test
    void changingIntoALessonAlreadyBookedIsRefused() {
        String id = book("M001", "L030");
        book("M001", "L031");
        assertEquals("You are already booked into that lesson.", system.changeBooking(id, "l031"));
        assertEquals(1, people("L030"));
    }

    @Test
    void attendedLessonKeepsItsReviewAndCannotBeCancelled() {
        String id = book("M001", "L030");
        assertEquals("Rating must be between 1 and 5.", system.attendLesson(id, "Good", 6));
        system.attendLesson(id, "Good", 4);
        assertEquals(4, system.findBooking(id).getRating());
        assertTrue(system.cancelBooking(id).startsWith("Cannot cancel"));
    }
}
