package slotsmith;

import java.util.ArrayList;
import java.util.List;

public class Timetable {
    private List<Lesson> lessons;

    public Timetable() {
        lessons = new ArrayList<>();
        initializeTimetable();
    }

    private void initializeTimetable() {
        // Prices per exercise type
        // Yoga=10, Zumba=12, Aquacise=8, BoxFit=15, BodyBlitz=14

        // MONTH 1 - Week 1
        lessons.add(new Lesson("L001", "Yoga",      "Saturday", "Morning",   10.0, 1, 1));
        lessons.add(new Lesson("L002", "Zumba",     "Saturday", "Afternoon", 12.0, 1, 1));
        lessons.add(new Lesson("L003", "Aquacise",  "Saturday", "Evening",    8.0, 1, 1));
        lessons.add(new Lesson("L004", "BoxFit",    "Sunday",   "Morning",   15.0, 1, 1));
        lessons.add(new Lesson("L005", "BodyBlitz", "Sunday",   "Afternoon", 14.0, 1, 1));
        lessons.add(new Lesson("L006", "Yoga",      "Sunday",   "Evening",   10.0, 1, 1));

        // MONTH 1 - Week 2
        lessons.add(new Lesson("L007", "Zumba",     "Saturday", "Morning",   12.0, 2, 1));
        lessons.add(new Lesson("L008", "BoxFit",    "Saturday", "Afternoon", 15.0, 2, 1));
        lessons.add(new Lesson("L009", "BodyBlitz", "Saturday", "Evening",   14.0, 2, 1));
        lessons.add(new Lesson("L010", "Aquacise",  "Sunday",   "Morning",    8.0, 2, 1));
        lessons.add(new Lesson("L011", "Yoga",      "Sunday",   "Afternoon", 10.0, 2, 1));
        lessons.add(new Lesson("L012", "Zumba",     "Sunday",   "Evening",   12.0, 2, 1));

        // MONTH 1 - Week 3
        lessons.add(new Lesson("L013", "BoxFit",    "Saturday", "Morning",   15.0, 3, 1));
        lessons.add(new Lesson("L014", "Yoga",      "Saturday", "Afternoon", 10.0, 3, 1));
        lessons.add(new Lesson("L015", "Aquacise",  "Saturday", "Evening",    8.0, 3, 1));
        lessons.add(new Lesson("L016", "BodyBlitz", "Sunday",   "Morning",   14.0, 3, 1));
        lessons.add(new Lesson("L017", "Zumba",     "Sunday",   "Afternoon", 12.0, 3, 1));
        lessons.add(new Lesson("L018", "BoxFit",    "Sunday",   "Evening",   15.0, 3, 1));

        // MONTH 1 - Week 4
        lessons.add(new Lesson("L019", "Aquacise",  "Saturday", "Morning",    8.0, 4, 1));
        lessons.add(new Lesson("L020", "BodyBlitz", "Saturday", "Afternoon", 14.0, 4, 1));
        lessons.add(new Lesson("L021", "Zumba",     "Saturday", "Evening",   12.0, 4, 1));
        lessons.add(new Lesson("L022", "Yoga",      "Sunday",   "Morning",   10.0, 4, 1));
        lessons.add(new Lesson("L023", "BoxFit",    "Sunday",   "Afternoon", 15.0, 4, 1));
        lessons.add(new Lesson("L024", "BodyBlitz", "Sunday",   "Evening",   14.0, 4, 1));

        // MONTH 2 - Week 5
        lessons.add(new Lesson("L025", "Yoga",      "Saturday", "Morning",   10.0, 5, 2));
        lessons.add(new Lesson("L026", "Aquacise",  "Saturday", "Afternoon",  8.0, 5, 2));
        lessons.add(new Lesson("L027", "BoxFit",    "Saturday", "Evening",   15.0, 5, 2));
        lessons.add(new Lesson("L028", "Zumba",     "Sunday",   "Morning",   12.0, 5, 2));
        lessons.add(new Lesson("L029", "BodyBlitz", "Sunday",   "Afternoon", 14.0, 5, 2));
        lessons.add(new Lesson("L030", "Yoga",      "Sunday",   "Evening",   10.0, 5, 2));

        // MONTH 2 - Week 6
        lessons.add(new Lesson("L031", "Zumba",     "Saturday", "Morning",   12.0, 6, 2));
        lessons.add(new Lesson("L032", "BodyBlitz", "Saturday", "Afternoon", 14.0, 6, 2));
        lessons.add(new Lesson("L033", "Yoga",      "Saturday", "Evening",   10.0, 6, 2));
        lessons.add(new Lesson("L034", "BoxFit",    "Sunday",   "Morning",   15.0, 6, 2));
        lessons.add(new Lesson("L035", "Aquacise",  "Sunday",   "Afternoon",  8.0, 6, 2));
        lessons.add(new Lesson("L036", "Zumba",     "Sunday",   "Evening",   12.0, 6, 2));

        // MONTH 2 - Week 7
        lessons.add(new Lesson("L037", "BoxFit",    "Saturday", "Morning",   15.0, 7, 2));
        lessons.add(new Lesson("L038", "Yoga",      "Saturday", "Afternoon", 10.0, 7, 2));
        lessons.add(new Lesson("L039", "Zumba",     "Saturday", "Evening",   12.0, 7, 2));
        lessons.add(new Lesson("L040", "BodyBlitz", "Sunday",   "Morning",   14.0, 7, 2));
        lessons.add(new Lesson("L041", "Aquacise",  "Sunday",   "Afternoon",  8.0, 7, 2));
        lessons.add(new Lesson("L042", "BoxFit",    "Sunday",   "Evening",   15.0, 7, 2));

        // MONTH 2 - Week 8
        lessons.add(new Lesson("L043", "Aquacise",  "Saturday", "Morning",    8.0, 8, 2));
        lessons.add(new Lesson("L044", "BoxFit",    "Saturday", "Afternoon", 15.0, 8, 2));
        lessons.add(new Lesson("L045", "BodyBlitz", "Saturday", "Evening",   14.0, 8, 2));
        lessons.add(new Lesson("L046", "Yoga",      "Sunday",   "Morning",   10.0, 8, 2));
        lessons.add(new Lesson("L047", "Zumba",     "Sunday",   "Afternoon", 12.0, 8, 2));
        lessons.add(new Lesson("L048", "BodyBlitz", "Sunday",   "Evening",   14.0, 8, 2));
    }

    public List<Lesson> getAllLessons() { return lessons; }

    public List<Lesson> getLessonsByDay(String day) {
        List<Lesson> result = new ArrayList<>();
        for (Lesson l : lessons)
            if (l.getDay().equalsIgnoreCase(day)) result.add(l);
        return result;
    }

    public List<Lesson> getLessonsByExercise(String type) {
        List<Lesson> result = new ArrayList<>();
        for (Lesson l : lessons)
            if (l.getExerciseType().equalsIgnoreCase(type)) result.add(l);
        return result;
    }

    public Lesson getLessonById(String id) {
        for (Lesson l : lessons)
            if (l.getLessonId().equalsIgnoreCase(id)) return l;
        return null;
    }

    public List<Lesson> getLessonsByMonth(int month) {
        List<Lesson> result = new ArrayList<>();
        for (Lesson l : lessons)
            if (l.getMonthNumber() == month) result.add(l);
        return result;
    }
}