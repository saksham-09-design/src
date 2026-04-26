package EmployeeMgmt;

import java.util.*;

public class EmployeeMain {
    private static ArrayList<Employee> employees = new ArrayList<>();
    public static void addEmployee(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Start Entering Employee Data");
        String isDone;
        int noOfEmployees = 0;
        do{
            noOfEmployees++;
            System.out.println("---------Employee "+noOfEmployees+"---------");
            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();
            System.out.print("Enter Employee Department: ");
            String department = sc.nextLine();
            sc.nextLine();
            System.out.print("Enter Employee Salary: ");
            double salary = sc.nextDouble();
            sc.nextLine();
            employees.add(new Employee(id, name, department, salary));
            System.out.println("Add another Employee(Y/N)?");
            isDone = sc.nextLine();
        } while(!isDone.equalsIgnoreCase("n"));
    }

    public static void displayEmployees(){
        System.out.println("Employee List:");
        for(Employee e:employees){
            System.out.println(e);
            System.out.println("--------------------");
        }
    }

    public static void searchEmployee(int emp_id){
        boolean notFound = true;
        for(Employee e:employees){
            if(e.getId() == emp_id){
                System.out.println("Employee Found");
                System.out.println(e);
                notFound = false;
                break;
            }
        }
        if(notFound){
            System.out.println("Employee Not Found");
        }
    }

    public static void searchEmployee(String emp_name){
        boolean notFound = true;
        for(Employee e:employees){
            if(e.getName().equalsIgnoreCase(emp_name)){
                System.out.println("Employee Found");
                System.out.println(e);
                notFound = false;
                break;
            }
        }
        if(notFound){
            System.out.println("Employee Not Found");
        }
    }

    public static void removeEmployee(int emp_id){
        Scanner sc = new Scanner(System.in);
        boolean notFound = true;
        for(Employee e:employees){
            if(e.getId() == emp_id){
                System.out.println(e);
                System.out.println("Remove the Employee(Y/N)?");
                String choice = sc.nextLine();
                if(choice.equalsIgnoreCase("y")){
                    employees.remove(e);
                    System.out.println("Employee Removed Successfully");
                } else{
                    System.out.println("Employee Not Removed");
                }
                notFound = false;
                break;
            }
        }
        if(notFound){
            System.out.println("Employee Not Found");
        }
    }

    public static void removeEmployee(String emp_name){
        Scanner sc = new Scanner(System.in);
        boolean notFound = true;
        for(Employee e:employees){
            if(e.getName().equalsIgnoreCase(emp_name)){
                System.out.println(e);
                System.out.println("Remove the Employee(Y/N)?");
                String choice = sc.nextLine();
                if(choice.equalsIgnoreCase("y")){
                    employees.remove(e);
                    System.out.println("Employee Removed Successfully");
                } else{
                    System.out.println("Employee Not Removed");
                }
                notFound = false;
                break;
            }
        }
        if(notFound){
            System.out.println("Employee Not Found");
        }
    }

    public static void sortEmployeeId(){
        employees = new ArrayList<>(new TreeSet<>(employees));
        displayEmployees();
    }

    public static void sortEmployeeName(){
        employees.sort(
                new Comparator<Employee>() {
                    @Override
                    public int compare(Employee o1, Employee o2) {
                        return o1.getName().compareTo(o2.getName());
                    }
                }
        );
        displayEmployees();
    }
    
    public static void removeDuplicates(){
        employees = new ArrayList<>(new LinkedHashSet<>(employees)); 
        displayEmployees();
    }
    
    public static void sortEmployeeSal(){
        employees.sort(Comparator.comparing(e -> e.getSalary()));
        displayEmployees();
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("----------Employee Management System----------");
        int choice;
        while(true) {
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employee");
            System.out.println("3. Search Employee By Id");
            System.out.println("4. Search Employee By Name");
            System.out.println("5. Remove Employee By Id");
            System.out.println("6. Remove Employee By Name");
            System.out.println("7. Sort Employee By ID");
            System.out.println("8. Sort Employee By Name");
            System.out.println("9. Remove Duplicates");
            System.out.println("10. Sort by Salary");
            System.out.println("Enter 0 for quiting");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            if (choice == 0) {
                break;
            }
            switch (choice) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    displayEmployees();
                    break;
                case 3:
                    System.out.print("Enter the EmployeeID: ");
                    int s_emp_id = sc.nextInt();
                    searchEmployee(s_emp_id);
                    break;
                case 4:
                    System.out.print("Enter the Employee Name: ");
                    String s_emp_name = sc.nextLine();
                    searchEmployee(s_emp_name);
                    break;
                case 5:
                    System.out.print("Enter the EmployeeID: ");
                    int r_emp_id = sc.nextInt();
                    removeEmployee(r_emp_id);
                    break;
                case 6:
                    System.out.print("Enter the Employee Name: ");
                    String r_emp_name = sc.nextLine();
                    removeEmployee(r_emp_name);
                    break;
                case 7:
                    System.out.println("Employees Sorted by Id");
                    sortEmployeeId();
                    break;
                case 8:
                    System.out.println("Employees Sorted by name");
                    sortEmployeeName();
                    break;
                case 9:
                    System.out.println("Employees collection after removing duplicates");
                    removeDuplicates();
                case 10:
                    System.out.println("Employees Sorted by Salary");
                    sortEmployeeSal();
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
