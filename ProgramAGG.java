import java.util.ArrayList;
import java.util.List;

public class ProgramAGG {
    private String programID;
    private String name;
    private String description;
    private List<Exercise> exercises;
    private String duration;
    private boolean complete;

    public ProgramAGG() {
        this.exercises = new ArrayList<>();
    }

    public ProgramAGG(String programID, String name) {
        this.programID = programID;
        this.name = name;
        this.exercises = new ArrayList<>();
    }

    public String getProgramID() {
        return programID;
    }

    public void setProgramID(String programID) {
        this.programID = programID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<Exercise> getExercises() {
        return exercises;
    }

    public void setExercises(List<Exercise> exercises) {
        this.exercises = exercises;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public boolean isComplete() {
        return complete;
    }

    public void setComplete(boolean complete) {
        this.complete = complete;
    }

    public void createProgram(String programID, String name) {
        this.programID = programID;
        this.name = name;
    }

    public void changeName(String name) {
        this.name = name;
    }

    public void changeDescription(String description) {
        this.description = description;
    }

    public void addExercise(Exercise exercise) {
        this.exercises.add(exercise);
    }

    public void removeExercise(Exercise exercise) {
        this.exercises.remove(exercise);
    }

    public void changeDuration(String duration) {
        this.duration = duration;
    }

    public void markComplete() {
        this.complete = true;
    }

    @Override
    public String toString() {
        return "ProgramAGG[programID=" + programID + ", name=" + name + ", description=" + description
                + ", exercises=" + exercises + ", duration=" + duration + ", complete=" + complete + "]";
    }
}
