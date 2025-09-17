//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        EnployeeBook book = new EnployeeBook();

        boolean added;
        added = book.addEmployee(new Employee("Иванов Петр Иванович", 1, 200));
        added = book.addEmployee(new Employee("Федоров Игорь Петрович", 2, 300));
        added = book.addEmployee(new Employee("Морозова Анна Николаевна", 3,150));
        added = book.addEmployee(new Employee("Кузнецов Виталий Андреевич", 4, 400));
        added = book.addEmployee(new Employee("Смирнов Сергей Николаевич", 5, 250));
        added = book.addEmployee(new Employee("Висягина Ольга Сергеевна",1,220));
        added = book.addEmployee(new Employee("Федоров Николай Петрович",2, 200));
        added = book.addEmployee(new Employee("Петров Иван Иванович", 3, 270));
        added = book.addEmployee(new Employee("Сергеева Анна Олеговна", 4, 350));
        added = book.addEmployee(new Employee("Алексеев Виктор Николаевич",5,320));
        added = book.addEmployee(new Employee("Николаев Максим Федорович",2,210));
        System.out.println();

        System.out.println("Добавление 11-го сотрудника: " + added);
        System.out.println();

        System.out.println("Все сотрудники: ");
        book.printAll();
        System.out.println();

        System.out.println("Средняя зарплата: " + book.getAverageSalary());
        System.out.println();

        System.out.println("Налоги: (PROPORTIONAL): ");
        book.printTaxes("PROPORTIONAL");
        System.out.println();

        System.out.println("Налоги: (PROGRESSIVE)");
        book.printTaxes("PROGRESSIVE");
        System.out.println();

        System.out.println("Первый сотрудник отдела 3 с зарплатой больше 200:");
        book.findFirstAbove(3,200);
        System.out.println();

        System.out.println("Первые 2 сотрудника с зарплатой меньше 250:");
        book.findEmployeesBelow(250, 2);
    }
}