import java.util.Random;

public class Main {
    private final static Random RANDOM = new Random();
    private final static String[] NAMES = {"Дмитрий", "Данил", "Андрей", "Михаил", "Владимир", "Николай" };
    private final static String[] SURNAMES = {"Дмитриев", "Данилов", "Андреев", "Михайлов", "Владимиров", "Николаев" };
    private final static String[] PATRONYMIC_NAMES = {"Дмитриевич", "Данилович", "Андреевич", "Михайлович", "Владимирович", "Николаевич" };
    private final static Employee[] EMPLOYEES = new Employee[10];

    private static void initEmployee() {
        for (int i = 0; i < EMPLOYEES.length; i++) {

            String fullName = SURNAMES[RANDOM.nextInt(SURNAMES.length)] + " " +
                    NAMES[RANDOM.nextInt(NAMES.length)] + " " +
                    PATRONYMIC_NAMES[RANDOM.nextInt(PATRONYMIC_NAMES.length)];

            EMPLOYEES[i] = new Employee(fullName, RANDOM.nextInt(1, 6), RANDOM.nextInt(100_000, 200_000));
        }
    }
    public static void main(String[] args) {
        initEmployee();
        print();
        System.out.println("Сумма зарплат сотрудников " + calculateSumOfSalaries());
        System.out.println("Сотрудник с мин зарапатой " + findEmloyeeWithMinSalary());
        System.out.println("Сотрудник с макс зарплатой " + findEmloyeeWithMaxSalary());
        System.out.println("Средняя зарплата " + calculateAverageOfSalaries());
        printFullNames();
    }

    private static void print() {
        for (Employee employee : EMPLOYEES)
            System.out.println(employee);
    }

    private static int calculateSumOfSalaries() {
        int sum = 0;
        for (Employee employee : EMPLOYEES) {
            sum += employee.getSalary();
        }
        return sum;
    }
    private static Employee findEmloyeeWithMinSalary(){
        Employee employeeWithMinSalary = null;
        for (Employee employee : EMPLOYEES) {
            if (employeeWithMinSalary == null || employee.getSalary() < employeeWithMinSalary.getSalary()) {
                employeeWithMinSalary = employee;

            }
        }
        return employeeWithMinSalary;
    }
    private static Employee findEmloyeeWithMaxSalary(){
        Employee employeeWithMaxSalary = null;
        for (Employee employee : EMPLOYEES) {
            if (employeeWithMaxSalary == null || employee.getSalary() > employeeWithMaxSalary.getSalary()) {
                employeeWithMaxSalary = employee;

            }
        }
        return employeeWithMaxSalary;

    }

    private static double calculateAverageOfSalaries() {
        return (double) calculateSumOfSalaries() / EMPLOYEES.length;
    }

    private static void printFullNames() {
        for (Employee employee : EMPLOYEES) {
            System.out.println(employee.getFullName());
        }
    }
}