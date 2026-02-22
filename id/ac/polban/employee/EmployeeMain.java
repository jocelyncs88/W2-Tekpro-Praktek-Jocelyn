package id.ac.polban.employee;

import id.ac.polban.employee.model.Department;
import id.ac.polban.employee.model.Employee;
import id.ac.polban.employee.model.EmploymentType;
import id.ac.polban.employee.service.EmployeeService;

public class EmployeeMain {
    public static void main(String[] args){

        //CONTOH

        Department it = new Department("IT");
        EmploymentType fullTime = new EmploymentType("Full Time");

        Employee e1 = new Employee("Jocelyn", it, fullTime, 10000000);
        Employee e2 = new Employee("Christina", it, fullTime, 25000000);

        EmployeeService service = new EmployeeService();
        service.addEmployee(e1);
        service.addEmployee(e2);

        //menampilkan sebelum naik gaji
        System.out.println("=== Sebelum Naik Gaji ===");
        printEmployee(service.getEmployee(e1.getId()));
        printEmployee(service.getEmployee(e2.getId()));

        //gaji e1: Jocelyn naik 10%
        service.raiseSalary(e1.getId(), 10);

        //tampilkan gaji setelah naik
        System.out.println("\n=== Gaji Akhir (e1 +10%) ===");
        printEmployee(service.getEmployee(e1.getId()));
        printEmployee(service.getEmployee(e2.getId()));
    }

    private static void printEmployee(Employee emp){
    if (emp == null){
        return;
    }

    System.out.println(
        "ID: " + emp.getId() +
        "\nName: " + emp.getName() +
        "\nDept: " + emp.getDepartment().getName() +
        "\nType: " + emp.getType().getType() +
        "\nSalary: " + emp.getSalary()
    );
    }
}