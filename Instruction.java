public class Instruction {
    private String description;

    public Instruction() {
    }

    public Instruction(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String instruction() {
        return description;
    }

    @Override
    public String toString() {
        return description;
    }
}
