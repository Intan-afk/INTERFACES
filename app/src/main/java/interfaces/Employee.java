package interfaces;

public abstract class Employee implements Payable {
    private final String name;
    private final String employeeId;
    public Employee(String name, String employeeId) {
        this.name = name;
        this.employeeId = employeeId;
    }
    public String getName() {
        return name;
    }
    public String getEmployeeId() {
        return employeeId;
    }
}
class SalariedEmployee extends Employee implements Payable{
    private final double weeklySalary;

    public SalariedEmployee(String name, String id, double salary) {
        super(name, id);
        this.weeklySalary = salary;
    }

    @Override
    public double getPaymentAmount() {
        return weeklySalary;
    }
}
class HourlyEmployee extends Employee implements Payable {
    private final double hourlyWage;
    private final double hoursWorked;

    public HourlyEmployee(String name, String id, double wage, double hours) {
        super(name, id);
        this.hourlyWage = wage;
        this.hoursWorked = hours;
    }

    @Override
    public double getPaymentAmount() {
        return hourlyWage * hoursWorked;
    }
}

