import java.util.ArrayList;
import java.util.List;

public class Department {
    private String name;
    private final List<Employee> employees;
    private final List<Employee> managers;

    public Department(String name) {
        this.name = name;
        this.employees = new ArrayList<>();
        this.managers = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public List<Employee> getManagers() {
        return managers;
    }

    public void create() {
        // Creation logic for department.
    }

    public void delete() {
        employees.forEach(emp -> emp.deleteLinkWorksFor());
        managers.clear();
        employees.clear();
    }

    public void updateName(String name) {
        this.name = name;
    }

    public void addEmployee(Employee employee) {
        if (employee != null && !employees.contains(employee)) {
            employees.add(employee);
            if (employee.getWorksFor() != this) {
                employee.createLinkWorksFor(this);
            }
        }
    }

    public void removeEmployee(Employee employee) {
        if (employees.remove(employee)) {
            if (employee.getWorksFor() == this) {
                employee.deleteLinkWorksFor();
            }
        }
    }

    public void createLinkManages(Employee manager) {
        if (manager != null && !managers.contains(manager)) {
            managers.add(manager);
        }
    }

    public void deleteLinkManages(Employee manager) {
        managers.remove(manager);
    }

    public void createLinkWorksFor(Employee employee) {
        addEmployee(employee);
    }

    public void deleteLinkWorksFor(Employee employee) {
        removeEmployee(employee);
    }

    @Override
    public String toString() {
        return "Department[name=" + name + ", employees=" + employees.size() + ", managers=" + managers.size() + "]";
    }
}
