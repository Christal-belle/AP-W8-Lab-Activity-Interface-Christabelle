package w8;

public abstract class Employee implements Payable {
    private final String name;
    private final String employeeId;

    public Employee(String name, String employeeId) {
        this.name = name;
        this.employeeId = employeeId;
    }

    public String getName() { return name; }
}
