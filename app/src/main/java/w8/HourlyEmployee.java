package w8;

public class HourlyEmployee extends Employee {
    private final double hourlySalary;
    private final int hour;

    public HourlyEmployee(String name, String id, double salary, int hour) {
        super(name, id);
        this.hourlySalary = salary;
        this.hour = hour;
    }

    @Override
    public double getPaymentAmount() {
        return hourlySalary * hour;
    }
}