import java.util.ArrayList;
import java.util.List;

public class Schedule {
    private List<DaySlot> daySlots;

    public Schedule() {
        this.daySlots = new ArrayList<>();
    }

    public Schedule(List<DaySlot> daySlots) {
        this.daySlots = daySlots;
    }

    public List<DaySlot> getDaySlots() {
        return daySlots;
    }

    public void setDaySlots(List<DaySlot> daySlots) {
        this.daySlots = daySlots;
    }

    public void addDaySlot(DaySlot daySlot) {
        this.daySlots.add(daySlot);
    }

    public void removeDaySlot(DaySlot daySlot) {
        this.daySlots.remove(daySlot);
    }

    public void scheduleSlot(DayEnum day, List<Exercise> exercises) {
        DaySlot slot = new DaySlot(day, day.name());
        slot.setExercises(exercises);
        this.daySlots.add(slot);
    }

    @Override
    public String toString() {
        return "Schedule[daySlots=" + daySlots + "]";
    }
}
