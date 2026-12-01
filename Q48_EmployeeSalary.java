class Employee {
    private double salary;

    public void setSalary(double salary) {
        if (salary > 0) {
            this.salary = salary;
        } else {
            System.out.println("Salary must be positive.");
        }
    }

    public double getSalary() {
        return salary;
    }
}

public class Q48_EmployeeSalary {
    public static void main(String[] args) {
        Employee employee = new Employee();
        employee.setSalary(2500);

        System.out.println("Salary = " + employee.getSalary());
        employee.setSalary(-100);
    }
}
