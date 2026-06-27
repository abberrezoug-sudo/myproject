public class Repetition {
    private int count;

    public Repetition() {
    }

    public Repetition(int count) {
        this.count = count;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public int count() {
        return count;
    }

    @Override
    public String toString() {
        return String.valueOf(count);
    }
}
