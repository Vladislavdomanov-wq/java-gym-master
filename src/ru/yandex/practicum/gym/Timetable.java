package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    private HashMap<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>> timetable = new HashMap<>();

    public void addNewTrainingSession(TrainingSession trainingSession) {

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

    public static class CounterOfTrainings {
        Coach coach;
        int count;

        public CounterOfTrainings(Coach coach, int count) {
            this.coach = coach;
            this.count = count;
        }
    }

    public List<CounterOfTrainings> getCountByCoaches() {
        List<TrainingSession> allSessions = new ArrayList<>();

        for (DayOfWeek day : timetable.keySet()) {
            allSessions.addAll(getTrainingSessionsForDay(day));
        }


        Map<Coach, Integer> counts = new HashMap<>();
        for (TrainingSession session : allSessions) {
            Coach coach = session.getCoach();
            counts.put(coach, counts.getOrDefault(coach, 0) + 1);
        }

        List<CounterOfTrainings> result = new ArrayList<>();
        for (Map.Entry<Coach, Integer> entry : counts.entrySet()) {
            result.add(new CounterOfTrainings(entry.getKey(), entry.getValue()));
        }

        result.sort((o1, o2) -> o2.count - o1.count);

        return result;
    }


}
