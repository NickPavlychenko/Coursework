public class EnployeeBook {
    private Employee[] employees;

    public EnployeeBook() {
        this.employees = new Employee[10];
    }

    public boolean addEmployee(Employee e) {
        for (int i = 0; i < employees.length; i++ ) {
            if (employees[i] == null) {
                employees[i] = e;
                return true;
            }
        }
        return false;
    }

    public Employee getById(int id) {
        for (Employee e : employees) {
            if (e != null && e.getId() == id) return e;
        }
        return null;
    }

    public void printAll() {
        for (Employee e : employees) {
            if (e != null) {
                System.out.println(e);
            }
        }
    }

    public double getAverageSalary() {
        double sum = 0;
        int count = 0;
        for (Employee e : employees) {
            if (e != null) {
                sum += e.getSalary();
                count++;
            }
            else break;
        }
        return count > 0 ? sum / count : 0;
    }

    public void printTaxes(String type) {
        for (Employee e : employees) {
            if (e == null) continue;
            double tax;
            switch (type) {
                case "PROPORTIONAL":
                    tax = e.getSalary() * 0.13;
                    break;
                case "PROGRESSIVE" :
                    if (e.getSalary() <= 150) tax = e.getSalary() * 0.13;
                    else if (e.getSalary() <= 350) tax = e.getSalary() * 0.17;
                    else tax = e.getSalary() * 0.21;
                    break;
                default:
                    tax = 0;
            }
            System.out.printf("Сотрудник ID=%d, налог: %.2f%n", e.getId(), tax);
        }
    }

    public void indexSalaryByDepartment(int dep, double percent) {
        for (Employee e : employees) {
            if (e != null && e.getDepartment() == dep) {
                e.setSalary(e.getSalary() * (1 + percent / 100));
            }
        }
    }

    public void findFirstAbove(int dep, double wage) {
        for (int i = 0; i < employees.length; i++) {
            Employee e = employees[i];
            if (e != null && e.getDepartment() == dep && e.getSalary() > wage) {
                System.out.println("Сотрудник № " + (i + 1) + ": ");
                e.printShortInfo();
                break;
            }
        }
    }
    public void findEmployeesBelow(double wage, int employeeNumber) {
        int count = 0;
        int i = 0;
        while (i < employees.length && count < employeeNumber) {
            Employee e = employees[i];
            if (e != null && e.getSalary() < wage) {
                e.printShortInfo();
                count++;
            }
            i++;
        }
    }
    public boolean contains(Employee emp) {
        for (Employee e : employees) {
            if (e != null && e.equals(emp)) return true;
        }
        return false;
    }
}


