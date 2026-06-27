import java.util.ArrayList;
import java.util.List;

public class Exercise {
    private String exerciseId;
    private String name;
    private String instructions;
    private String instructionalMediaPreview;
    private String instructionalVideo;
    private String instructionalImages;
    private Set sets;
    private Frequency frequency;
    private boolean complete;

    public Exercise() {
        this.sets = new Set();
        this.frequency = new Frequency();
    }

    public Exercise(String exerciseId, String name) {
        this.exerciseId = exerciseId;
        this.name = name;
        this.sets = new Set();
        this.frequency = new Frequency();
    }

    public String getExerciseId() {
        return exerciseId;
    }

    public void setExerciseId(String exerciseId) {
        this.exerciseId = exerciseId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getInstructions() {
        return instructions;
    }

    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }

    public String getInstructionalMediaPreview() {
        return instructionalMediaPreview;
    }

    public void setInstructionalMediaPreview(String instructionalMediaPreview) {
        this.instructionalMediaPreview = instructionalMediaPreview;
    }

    public String getInstructionalVideo() {
        return instructionalVideo;
    }

    public void setInstructionalVideo(String instructionalVideo) {
        this.instructionalVideo = instructionalVideo;
    }

    public String getInstructionalImages() {
        return instructionalImages;
    }

    public void setInstructionalImages(String instructionalImages) {
        this.instructionalImages = instructionalImages;
    }

    public Set getSets() {
        return sets;
    }

    public void setSets(Set sets) {
        this.sets = sets;
    }

    public Frequency getFrequency() {
        return frequency;
    }

    public void setFrequency(Frequency frequency) {
        this.frequency = frequency;
    }

    public boolean isComplete() {
        return complete;
    }

    public void setComplete(boolean complete) {
        this.complete = complete;
    }

    public Exercise createExercise(String exerciseId, String name) {
        return new Exercise(exerciseId, name);
    }

    public void markComplete() {
        this.complete = true;
    }

    public void changeInstructions(String instructions) {
        this.instructions = instructions;
    }

    public void changeFrequency(Frequency frequency) {
        this.frequency = frequency;
    }

    public void addSet(Set set) {
        this.sets = set;
    }

    public void removeSet() {
        this.sets = new Set();
    }

    public void changeName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Exercise[exerciseId=" + exerciseId + ", name=" + name + ", instructions=" + instructions
                + ", sets=" + sets + ", frequency=" + frequency + ", complete=" + complete + "]";
    }
}
