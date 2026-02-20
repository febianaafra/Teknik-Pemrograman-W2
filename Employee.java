/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author febianaafra
 */
package id.ac.polban.employee.model;

public class Employee {
    private static int employeeCount = 0;
    private static final String COMPANY_NAME = "POLBAN";

    private int id;
    private String name;
    private Department department;
    private EmploymentType type;
    private double salary;

    public Employee(int id, String name, Department department, EmploymentType type, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.type = type;
        this.salary = salary;
        employeeCount++;  // increment setiap objek dibuat
    }

    public static int getEmployeeCount() {
        return employeeCount;
    }

    public static String getCompanyName() {
        return COMPANY_NAME;
    }

    // Getter dan Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
    public EmploymentType getType() { return type; }
    public void setType(EmploymentType type) { this.type = type; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", department=" + (department != null ? department.getName() : "Tidak ada") +
                ", type=" + (type != null ? type.getType() : "Tidak ada") +
                ", salary=" + salary +
                '}';
    }
}
