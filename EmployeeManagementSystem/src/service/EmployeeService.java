package service;

import model.Employee;
import java.util.*;

public class EmployeeService {
    private Map<Integer, Employee> employees = new HashMap<>();
    private int nextId = 1;

    // Add Employee
    public void addEmployee(String name, String department, double salary, String email, String phone) {
        Employee emp = new Employee(nextId++, name, department, salary, email, phone);
        employees.put(emp.getId(), emp);
        System.out.println("✅ Employee added successfully! ID: " + emp.getId());
    }

    // View All Employees
    public void viewAllEmployees() {
        if (employees.isEmpty()) {
            System.out.println("⚠️ No employees found!");
            return;
        }
        System.out.println("\n📋 All Employees:");
        System.out.println("=".repeat(80));
        employees.values().forEach(System.out::println);
        System.out.println("=".repeat(80));
        System.out.println("Total Employees: " + employees.size());
    }

    // ADD THIS METHOD - Returns count of employees
    public int viewAllEmployeesCount() {
        return employees.size();
    }

    // Search Employee by ID
    public Employee searchEmployee(int id) {
        Employee emp = employees.get(id);
        if (emp == null) {
            System.out.println("❌ Employee with ID " + id + " not found!");
        }
        return emp;
    }

    // Update Employee
    public void updateEmployee(int id, String name, String department, double salary, String email, String phone) {
        Employee emp = employees.get(id);
        if (emp != null) {
            emp.setName(name);
            emp.setDepartment(department);
            emp.setSalary(salary);
            emp.setEmail(email);
            emp.setPhone(phone);
            System.out.println("✅ Employee updated successfully!");
        } else {
            System.out.println("❌ Employee not found!");
        }
    }

    // Delete Employee
    public void deleteEmployee(int id) {
        Employee removed = employees.remove(id);
        if (removed != null) {
            System.out.println("✅ Employee deleted successfully!");
        } else {
            System.out.println("❌ Employee not found!");
        }
    }

    // Get Employees by Department
    public List<Employee> getEmployeesByDepartment(String department) {
        return employees.values().stream()
                .filter(e -> e.getDepartment().equalsIgnoreCase(department))
                .toList();
    }

    // Get Total Salary Budget
    public double getTotalSalaryBudget() {
        return employees.values().stream()
                .mapToDouble(Employee::getSalary)
                .sum();
    }

    // Get Average Salary
    public double getAverageSalary() {
        return employees.isEmpty() ? 0 : getTotalSalaryBudget() / employees.size();
    }
}