import service.EmployeeService;
import model.Employee;
import java.util.*;

public class Main {
    private static EmployeeService service = new EmployeeService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("\n🔥 EMPLOYEE MANAGEMENT SYSTEM 🔥");
        System.out.println("=".repeat(40));

        while (true) {
            showMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> viewAllEmployees();
                case 3 -> searchEmployee();
                case 4 -> updateEmployee();
                case 5 -> deleteEmployee();
                case 6 -> viewByDepartment();
                case 7 -> showStatistics();
                case 8 -> {
                    System.out.println("👋 Exiting... Have a great day!");
                    System.exit(0);
                }
                default -> System.out.println("❌ Invalid choice! Try again.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n📌 MENU:");
        System.out.println("1. Add Employee");
        System.out.println("2. View All Employees");
        System.out.println("3. Search Employee");
        System.out.println("4. Update Employee");
        System.out.println("5. Delete Employee");
        System.out.println("6. View by Department");
        System.out.println("7. Statistics");
        System.out.println("8. Exit");
    }

    private static void addEmployee() {
        System.out.println("\n➕ ADD NEW EMPLOYEE");
        String name = getStringInput("Name: ");
        String dept = getStringInput("Department: ");
        double salary = getDoubleInput("Salary: ₹");
        String email = getStringInput("Email: ");
        String phone = getStringInput("Phone: ");
        service.addEmployee(name, dept, salary, email, phone);
    }

    private static void viewAllEmployees() {
        service.viewAllEmployees();
    }

    private static void searchEmployee() {
        int id = getIntInput("Enter Employee ID: ");
        Employee emp = service.searchEmployee(id);
        if (emp != null) {
            System.out.println("\n🔍 Employee Found:");
            System.out.println(emp);
        }
    }

    private static void updateEmployee() {
        int id = getIntInput("Enter Employee ID to update: ");
        Employee existing = service.searchEmployee(id);
        if (existing != null) {
            System.out.println("\n✏️ UPDATE EMPLOYEE (Press Enter to keep current value)");
            String name = getStringInput("Name (" + existing.getName() + "): ");
            String dept = getStringInput("Department (" + existing.getDepartment() + "): ");
            String salaryStr = getStringInput("Salary (" + existing.getSalary() + "): ");
            String email = getStringInput("Email (" + existing.getEmail() + "): ");
            String phone = getStringInput("Phone (" + existing.getPhone() + "): ");

            // Use existing values if user presses Enter
            name = name.isEmpty() ? existing.getName() : name;
            dept = dept.isEmpty() ? existing.getDepartment() : dept;
            double salary = salaryStr.isEmpty() ? existing.getSalary() : Double.parseDouble(salaryStr);
            email = email.isEmpty() ? existing.getEmail() : email;
            phone = phone.isEmpty() ? existing.getPhone() : phone;

            service.updateEmployee(id, name, dept, salary, email, phone);
        }
    }

    private static void deleteEmployee() {
        int id = getIntInput("Enter Employee ID to delete: ");
        System.out.print("Are you sure? (y/n): ");
        if (scanner.nextLine().equalsIgnoreCase("y")) {
            service.deleteEmployee(id);
        } else {
            System.out.println("❌ Deletion cancelled!");
        }
    }

    private static void viewByDepartment() {
        String dept = getStringInput("Enter Department: ");
        List<Employee> list = service.getEmployeesByDepartment(dept);
        if (list.isEmpty()) {
            System.out.println("⚠️ No employees in " + dept + " department!");
        } else {
            System.out.println("\n📋 Employees in " + dept + ":");
            list.forEach(System.out::println);
            System.out.println("Total: " + list.size());
        }
    }

    private static void showStatistics() {
        System.out.println("\n📊 STATISTICS:");
        System.out.println("Total Employees: " + service.viewAllEmployeesCount());
        System.out.println("Total Salary Budget: ₹" + service.getTotalSalaryBudget());
        System.out.println("Average Salary: ₹" + service.getAverageSalary());
    }

    // Helper methods
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("❌ Please enter a valid number!");
            }
        }
    }

    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("❌ Please enter a valid amount!");
            }
        }
    }
}