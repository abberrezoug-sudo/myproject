public class Junior extends Employee {
    public Junior(String name, String dateOfBirth, int salary) {
        super(name, dateOfBirth, salary);
    }

    protected Junior(Employee employee) {
        super(employee);
    }

    public void create() {
        // Junior-specific creation logic.
    }

    public void delete() {
        super.delete();
    }

    public void generalizeEmployee() {
        // Could return an Employee instance if needed.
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
        return "Junior[" + super.toString() + "]";
    }
}
