import java.util.ArrayList;
import java.util.List;

public class Employee {
    private String name;
    private final String dateOfBirth;
    private int salary;
    private Department worksFor;
    private Employee boss;
    private final List<Employee> manages;

    public Employee(String name, String dateOfBirth, int salary) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.salary = salary;
        this.manages = new ArrayList<>();
    }

    protected Employee(Employee other) {
        this.name = other.name;
        this.dateOfBirth = other.dateOfBirth;
        this.salary = other.salary;
        this.worksFor = other.worksFor;
        this.boss = other.boss;
        this.manages = new ArrayList<>(other.manages);
    }

    public String getName() {
        return name;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public int getSalary() {
        return salary;
    }

    public Department getWorksFor() {
        return worksFor;
    }

    public Employee getBoss() {
        return boss;
    }

    public List<Employee> getManages() {
        return manages;
    }

    public void updateName(String name) {
        this.name = name;
    }

    public void updateSalary(int salary) {
        this.salary = salary;
    }

    public void createLinkWorksFor(Department department) {
        if (this.worksFor != null) {
            this.worksFor.removeEmployee(this);
        }
        this.worksFor = department;
        if (department != null && !department.getEmployees().contains(this)) {
            department.addEmployee(this);
        }
    }

    public void deleteLinkWorksFor() {
        if (worksFor != null) {
            worksFor.removeEmployee(this);
            worksFor = null;
        }
    }

    public Junior specializeJunior() {
        Junior junior = new Junior(this);
        return junior;
    }

    public Senior specializeSenior() {
        Senior senior = new Senior(this);
        return senior;
    }

    public void addManagedEmployee(Employee employee) {
        if (employee != null && !manages.contains(employee)) {
            manages.add(employee);
            employee.boss = this;
        }
    }

    public void removeManagedEmployee(Employee employee) {
        if (manages.remove(employee)) {
            if (employee != null && employee.boss == this) {
                employee.boss = null;
            }
        }
    }

    public void create() {
        // Creation logic can be implemented if necessary.
    }

    public void delete() {
        deleteLinkWorksFor();
        if (boss != null && boss.getManages().contains(this)) {
            boss.removeManagedEmployee(this);
        }
        manages.forEach(emp -> emp.boss = null);
        manages.clear();
    }

    @Override
    public String toString() {
        return "Employee[name=" + name + ", dateOfBirth=" + dateOfBirth + ", salary=" + salary
                + ", worksFor=" + (worksFor != null ? worksFor.getName() : "none")
                + ", boss=" + (boss != null ? boss.getName() : "none") + "]";
    }
}
