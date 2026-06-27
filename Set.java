public class Set {
    private Repetition repetitions;

    public Set() {
        this.repetitions = new Repetition();
    }

    public Set(Repetition repetitions) {
        this.repetitions = repetitions;
    }

    public Repetition getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(Repetition repetitions) {
        this.repetitions = repetitions;
    }

    @Override
    public String toString() {
        return "Set[repetitions=" + repetitions + "]";
    }
}
