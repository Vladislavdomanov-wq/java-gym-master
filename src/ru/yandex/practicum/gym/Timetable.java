package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    private HashMap<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>> timetable = new HashMap<>();

    public void addNewTrainingSession(TrainingSession trainingSession) {
        //сохраняем занятие в расписании
        timetable.computeIfAbsent(trainingSession.getDayOfWeek(), k -> new TreeMap<>())
                .computeIfAbsent(trainingSession.getTimeOfDay(), k -> new ArrayList<>())
                .add(trainingSession);
    }

    public List<TrainingSession> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        TreeMap<TimeOfDay, List<TrainingSession>> dailySchedule = timetable.get(dayOfWeek);
        if (dailySchedule == null) {
            return new ArrayList<>();
        } else {
            List<TrainingSession> result = new ArrayList<>();
            for (Map.Entry<TimeOfDay, List<TrainingSession>> entry : dailySchedule.entrySet()) {
                result.addAll(entry.getValue());
            }
            return result;
        }


    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        TreeMap<TimeOfDay, List<TrainingSession>> dailySchedule = timetable.get(dayOfWeek);
        if (dailySchedule == null) {
            return new ArrayList<>();
        }
        List<TrainingSession> sessions = dailySchedule.get(timeOfDay);

        if (sessions == null) {
            return new ArrayList<>();
        }

        return sessions;
    }


}
