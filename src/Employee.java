public class Employee {
    private static int counter = 1;

    private int id;
    private String fullName;
    private int department;
    private double salary;

    public Employee(String fullName, int department, double salary) {
        this.id = counter++;
        this.fullName = fullName;
        this.department = department;
        this.salary = salary;
    }
    public int getId() { return id; }
    public String getFullName() { return fullName; }
    public int getDepartment() { return department; }
    public double getSalary() { return salary; }

    public void setDepartment(int department) { this.department = department; }
    public void setSalary(double salary) { this.salary = salary; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Employee employee = (Employee) obj;
        return Double.compare(employee.salary, salary) == 0;
    }

    @Override
    public String toString() {
        return "ID: " + id + " , ФИО: " + fullName + " , Отдел: " + department + " , Зарплата: " + salary;
    }

    public void printShortInfo() {
        System.out.println( "ФИО: " + fullName + " ,Зарплата: " + salary );
    }
}



