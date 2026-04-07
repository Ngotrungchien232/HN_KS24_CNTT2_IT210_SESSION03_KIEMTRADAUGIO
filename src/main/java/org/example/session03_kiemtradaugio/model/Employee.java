package org.example.session03_kiemtradaugio.model;

public class Employee {
    // tạo một constructor có tham số để khởi tạo các thuộc tính của đối tượng Employee
    // các tính thuộc gồm có như sau: id, fullName, department, salary
    private int id;
    private String fullName;
    private String department;
    private double salary;

    public Employee() {}

    public Employee(int id, String fullName, String department, double salary) {
        this.id = id;
        this.fullName = fullName;
        this.department = department;
        this.salary = salary;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    // thêm setter và getter cho các thuộc tính của đối tượng Employee

}

