/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polban.employee.service;

import id.ac.polban.employee.model.Employee;
import id.ac.polban.employee.model.Employee;
import java.util.HashMap;
import java.util.Map;

public class EmployeeService {
    private Map<Integer, Employee> employees = new HashMap<>();

    public void addEmployee(Employee emp) {
        if (emp != null) {
            employees.put(emp.getId(), emp);
        }
    }

    public Employee getEmployee(int id) {
        return employees.get(id);
    }

    public void raiseSalary(int id, double percent) {
        Employee emp = getEmployee(id);
        if (emp != null) {
            double newSalary = emp.getSalary() * (1 + percent / 100);
            emp.setSalary(newSalary);
            System.out.println("Gaji " + emp.getName() + " dinaikkan menjadi Rp " + newSalary);
        } else {
            System.out.println("Karyawan ID " + id + " tidak ditemukan.");
        }
    }

    // method tambahan opsional untuk cek
    public void tampilkanSemua() {
        System.out.println("Total karyawan: " + employees.size());
        for (Employee e : employees.values()) {
            System.out.println(e);
        }
    }
}