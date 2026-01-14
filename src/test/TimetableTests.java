package test;

import main.models.Age;
import main.models.Coach;
import main.models.DayOfWeek;
import main.models.Group;
import main.models.TimeOfDay;
import main.models.TrainingSession;
import main.timetable.Timetable;
import org.junit.Test;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.Assert.assertEquals;

public class TimetableTests {

    @Test
    public void testGetTrainingSessionsForDaySingleSession() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        TrainingSession session = new TrainingSession(
                group, coach, DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(session);

        assertEquals(1, timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).size());
        assertEquals(0, timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY).size());
    }

    @Test
    public void testGetTrainingSessionsForDayMultipleSessions() {
        Timetable timetable = new Timetable();
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        Group adult = new Group("Взрослые", Age.ADULT, 90);
        Group child = new Group("Дети", Age.CHILD, 60);

        timetable.addNewTrainingSession(new TrainingSession(
                adult, coach, DayOfWeek.THURSDAY, new TimeOfDay(20, 0)));
        timetable.addNewTrainingSession(new TrainingSession(
                child, coach, DayOfWeek.THURSDAY, new TimeOfDay(13, 0)));

        List<TrainingSession> thursday = timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY);

        assertEquals(2, thursday.size());
        assertEquals(13, thursday.get(0).getTimeOfDay().getHours());
        assertEquals(20, thursday.get(1).getTimeOfDay().getHours());
    }

    @Test
    public void testGetTrainingSessionsForDayAndTime() {
        Timetable timetable = new Timetable();

        Group group = new Group("Дети", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        TrainingSession session = new TrainingSession(
                group, coach, DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(session);

        assertEquals(1, timetable
                .getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(13, 0))
                .size());

        assertEquals(0, timetable
                .getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(14, 0))
                .size());
    }

    // Дополнительные тесты

    @Test
    public void testMultipleSessionsSameTime() {
        Timetable timetable = new Timetable();
        Group group = new Group("Дети", Age.CHILD, 60);

        Coach c1 = new Coach("Иванов", "Иван", "Иваныч");
        Coach c2 = new Coach("Петров", "Пётр", "Петрович");

        timetable.addNewTrainingSession(new TrainingSession(
                group, c1, DayOfWeek.MONDAY, new TimeOfDay(10, 0)));
        timetable.addNewTrainingSession(new TrainingSession(
                group, c2, DayOfWeek.MONDAY, new TimeOfDay(10, 0)));

        assertEquals(2, timetable
                .getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(10, 0))
                .size());
    }

}

