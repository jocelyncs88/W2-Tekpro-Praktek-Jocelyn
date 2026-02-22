package id.ac.polban.employee.model;

public class Employee {
    private static int counter = 1; //Auto-increment ID yg membuat nilai ID bertambah otomatis setiap objek baru dibuat
    private int id;
    private String name;
    private Department department;
    private EmploymentType type;
    private double salary;
    
    public Employee(String name, Department department, EmploymentType type, double salary) {
        this.id = counter++; //akan bertambah ketika ada penambahan employee
        this.name = name;
        this.department = department;
        this.type = type;
        this.salary = salary;
    }
 
    public int getId() {
        return id;
    }

    /*disini saya menghapus setID() karena ketika ID sudah dibuat, ia tidak bisa diubah lagi. 
    ID hanya diset saat constructor */

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Department getDepartment() {
        return department;
    }
    public void setDepartment(Department department) {
        this.department = department;
    }
    public EmploymentType getType() {
        return type;
    }
    public void setType(EmploymentType type) {
        this.type = type;
    }
    public double getSalary() {
        return salary;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }
}
