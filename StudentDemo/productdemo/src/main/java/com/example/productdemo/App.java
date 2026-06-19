package com.example.productdemo;

import java.util.List;

public class App {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        //INSERT
        
//        Student s1 = new Student(
//                104,
//                "Sravani",
//                "CSE"
//        );
//
//        dao.save(s1);
//
//        System.out.println("Inserted Successfully");
       
        // READ ONE

//        Student st = dao.getStudent(103);
//
//        if(st != null) {
//            System.out.println("ID : " + st.getId());
//            System.out.println("Name : " + st.getName());
//            System.out.println("Course : " + st.getCourse());
//        }
//        else {
//            System.out.println("Student Not Found");
//        }

//        // READ ALL
//
//     
        List<Student> students = dao.getAllStudents();

        for(Student st : students) {

            System.out.println(
                    st.getId() + " " +
                    st.getName() + " " +
                    st.getCourse()
            );
        }
//       
//        // UPDATE
//
//        dao.updateStudent(
//                104,
//                "AI & ML"
//        );
//
//        System.out.println("Updated Successfully");
//  
//        // DELETE
//        
//    
//        dao.deleteStudent(102);
//
//        System.out.println("Deleted Successfully");
//       

    }
}