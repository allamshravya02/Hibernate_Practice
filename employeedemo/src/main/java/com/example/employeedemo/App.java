package com.example.employeedemo;

import java.util.List;
public class App {

    public static void main(String[] args) {

        EmployeeDAO dao = new EmployeeDAO();

        //INSERT
       
//        Employee e = new Employee(
//                107,
//                "Shravya",
//                "Retails",
//                20000
//        );
//
//        dao.save(e);
//
//        System.out.println("Inserted Successfully");       
        // READ ONE

//        Employee e = dao.getEmployee(103);
//
//        if(e != null) {
//            System.out.println("ID : " + e.getId());
//            System.out.println("Name : " + e.getName());
//            System.out.println("Department : " + e.getDept());
//            System.out.println("Salary : " + e.getSalary());
//        }
//        else {
//            System.out.println("Employee Not Found");
//        }
//
////        // READ ALL
////
//     
//        List<Employee> students = dao.getAllEmployees();
//
//        for(Employee e: students) {
//
//            System.out.println(
//                    e.getId() + " " +
//                    e.getName() + " " +
//                    e.getDept() + " " +
//                    e.getSalary()
//            );
//        }
////       
////        // UPDATE
////
        dao.updateEmployee(
                105,
                "Logistics"
        );

        System.out.println("Updated Successfully");
////  
////        // DELETE
////        
////    
//        dao.deleteEmployee(102);
//
//        System.out.println("Deleted Successfully");
////       

    }
}