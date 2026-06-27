public class Senior extends Employee {
    private String experience;

    public Senior(String name, String dateOfBirth, int salary, String experience) {
        super(name, dateOfBirth, salary);
        this.experience = experience;
    }

    protected Senior(Employee employee) {
        super(employee);
    }

    public String getExperience() {
        return experience;
    }

    public void setExperience(String experience) {
        this.experience = experience;
    }

    public void create() {
        // Senior-specific creation logic.
    }

    public void delete() {
        super.delete();
    }

    public void updateExperience(String experience) {
        this.experience = experience;
    }

    public void generalizeEmployee() {
        // Could return Employee instance if needed.
    }

    public void createLinksSupervisedBy(Employee supervisor) {
        if (supervisor != null) {
            supervisor.addManagedEmployee(this);
        }
    }

    public void deleteLinksSupervisedBy(Employee supervisor) {
        if (supervisor != null) {
            supervisor.removeManagedEmployee(this);
        }
    }

    @Override
    public String toString() {
        return "Senior[" + super.toString() + ", experience=" + experience + "]";
    }
}
