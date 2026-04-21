
package Testing;
import DepartmentDAO.DepartmentDAOClass;
import EmployeeDAO.EmployeesDAO;


import java.sql.SQLException;
import java.util.Scanner;

public class Test {

    public static void main(String[] args) throws SQLException {

        Scanner scanner = new Scanner(System.in);
//
//        DepartmentDAOClass departmentDAO = new DepartmentDAOClass();
//
//
//        System.out.println("Please, Enter the Department name  : " );
//        String deptName = scanner.nextLine();
//
//        departmentDAO.addDepartment(deptName);
//
//
        EmployeesDAO employeesdao = new EmployeesDAO();


        System.out.println("plss , Enter Employees details");
        System.out.println("Enter Emp name");
        String Empname = scanner.nextLine();


        System.out.println("Enter age");
        int Empage = scanner.nextInt();


        System.out.println("Enter salary");
        int Empsalary = scanner.nextInt();


        System.out.println("Enter DeptID");
        int Empdeptid = scanner.nextInt();

        employeesdao.addEmployees(Empname , Empage , Empsalary , Empdeptid);











//
//        Features (IMPORTANT)
//        1. Add Department
//        2. Add Employee
//        3. View Employees (with Department Name)
//        4. Update Salary
//        5. Delete Employee
//        6. Search Employee
//
//
//
//        Test Idea

//        1. Add Department
//        2. Add Employee
//        3. View Employees
//        4. Update Salary
//        5. Delete Employee
//        6. Search Employee
//        7. Exit
    }
}