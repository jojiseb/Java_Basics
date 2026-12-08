package OOP.Introduction;


class EmployeeEx {
    String name;
    String empId;
    int salary;

    public EmployeeEx() {
        this("John Doe", "default_emp", 20000);
    }

    public EmployeeEx(String name, String empId, int salary) {
        this.name = name;
        this.empId = empId;
        this.salary = salary;
    }

    public void employeeDetails() {
        System.out.println("\nDetails : ");
        System.out.println("Name : "+this.name);
        System.out.println("EmpId : "+this.empId);
        System.out.println("Salary : "+this.salary);
    }

}

public class Employee {
    public static void main(String[] args) {
        EmployeeEx defaultEmp = new EmployeeEx();
        defaultEmp.employeeDetails();

        EmployeeEx param = new EmployeeEx("Param", "emp-param-1", 30000);
        param.employeeDetails();
    }
}
