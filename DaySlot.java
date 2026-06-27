import java.util.ArrayList;
import java.util.List;

public class DaySlot {
    private DayEnum day;
    private String name;
    private List<Exercise> exercises;

    public DaySlot() {
        this.exercises = new ArrayList<>();
    }

    public DaySlot(DayEnum day, String name) {
        this.day = day;
        this.name = name;
        this.exercises = new ArrayList<>();
    }

    public DayEnum getDay() {
        return day;
    }

    public void setDay(DayEnum day) {
        this.day = day;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Exercise> getExercises() {
        return exercises;
    }

    public void setExercises(List<Exercise> exercises) {
        this.exercises = exercises;
    }

    public void addExercise(Exercise exercise) {
        this.exercises.add(exercise);
    }

    public void removeExercise(Exercise exercise) {
        this.exercises.remove(exercise);
    }

    public void setDaySlot(DayEnum day, List<Exercise> exercises) {
        this.day = day;
        this.exercises = exercises;
    }

    public List<Exercise> exercises() {
        return exercises;
    }

    @Override
    public String toString() {
        return "DaySlot[day=" + day + ", name=" + name + ", exercises=" + exercises + "]";
    }
}
