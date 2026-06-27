public class Frequency {
    private int numberOfUnits;
    private String unitOfTime;

    public Frequency() {
    }

    public Frequency(int numberOfUnits, String unitOfTime) {
        this.numberOfUnits = numberOfUnits;
        this.unitOfTime = unitOfTime;
    }

    public int getNumberOfUnits() {
        return numberOfUnits;
    }

    public void setNumberOfUnits(int numberOfUnits) {
        this.numberOfUnits = numberOfUnits;
    }

    public String getUnitOfTime() {
        return unitOfTime;
    }

    public void setUnitOfTime(String unitOfTime) {
        this.unitOfTime = unitOfTime;
    }

    public String frequency() {
        return numberOfUnits + " " + unitOfTime;
    }

    @Override
    public String toString() {
        return frequency();
    }
}
