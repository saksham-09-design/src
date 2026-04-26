package Sort_Comparable;

import java.util.*;

public class TreeSetPractice {
    public static void main(String[] args) {

        ArrayList<String> stringArrayList = new ArrayList<>();
        stringArrayList.add("orange");
        stringArrayList.add("white");
        stringArrayList.add("green");
        stringArrayList.add("blue");
        stringArrayList.add("orange");
        stringArrayList.add("white");
        stringArrayList.add("green");
        stringArrayList.add("blue");
        stringArrayList.add("orange");
        stringArrayList.add("white");
        stringArrayList.add("green");
        stringArrayList.add("blue");

        System.out.println(stringArrayList);

        // no duplicates + sort
        TreeSet<String> stringTreeSet = new TreeSet<>(stringArrayList);
        System.out.println(stringTreeSet);

        ArrayList<Employee> employeeArrayList = new ArrayList<>();
        //Adding the employees
        employeeArrayList.add(new Employee("101","Sam","IT",10000D));
        employeeArrayList.add(new Employee("102","Dean","HR",30000D));
        employeeArrayList.add(new Employee("103","Mary","Finance",25000D));
        employeeArrayList.add(new Employee("104","John","Operations",20000D));
        employeeArrayList.add(new Employee("101","Sam","IT",10000D));
        employeeArrayList.add(new Employee("102","Dean","HR",30000D));
        employeeArrayList.add(new Employee("103","Mary","Finance",25000D));
        employeeArrayList.add(new Employee("104","John","Operations",20000D));

        for(Employee employee:employeeArrayList){
            System.out.println(employee);
        }

        //remove duplicate employees
        System.out.println("------------Employee Set----------------");
        HashSet<Employee> employeeHashSet = new HashSet<>(employeeArrayList);
        for(Employee employee:employeeHashSet){
            System.out.println(employee);
        }

        //remove duplicate employees + maintain insertion order
        System.out.println("------------Employee LinkedHashSet----------------");
        LinkedHashSet<Employee> employeeLinkedHashSet = new LinkedHashSet<>(employeeArrayList);
        for(Employee employee:employeeLinkedHashSet){
            System.out.println(employee);
        }

        System.out.println("------------Employee Tree Set----------------");
        //remove duplicate employees + sort them by id
        TreeSet<Employee> employeeTreeSet = new TreeSet<>(employeeArrayList);
        for(Employee employee:employeeTreeSet){
            System.out.println(employee);
        }


        //Sort the employees
        // if class has a natural order -- implements Comparable<E>
        Collections.sort(employeeArrayList);
        System.out.println("------------Employee Sorted List----------------");
        for(Employee employee:employeeArrayList){
            System.out.println(employee);
        }

        // Creating a seperate Comparator class and creating the instance for the same
        //Collections.sort(employeeArrayList, new EmployeeSalaryCompartor());

        // Doing anonymous implementation
//        Collections.sort(employeeArrayList, new Comparator<Employee>() {
//            @Override
//            public int compare(Employee o1, Employee o2) {
//                return o1.getSalary().compareTo(o2.getSalary());
//            }
//        });
// Lambda Implementation
        //Collections.sort(employeeArrayList,Comparator.comparing(e -> e.getSalary()));

        employeeArrayList.sort(new EmployeeSalaryCompartor());

        System.out.println("------------Employee Sorted List By Salary----------------");
        for(Employee employee:employeeArrayList){
            System.out.println(employee);
        }
        //sort - natural order
        //number - asc
        //Collections.reverse(employeeArrayList);
        // Wrapper; String
        // implements Comparable<E>

        //Sort - natural order
    }
}
 