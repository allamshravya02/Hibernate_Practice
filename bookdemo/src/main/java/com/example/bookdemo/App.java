package com.example.bookdemo;

import java.util.List;
public class App {

    public static void main(String[] args) {

       BookDAO dao = new BookDAO();

        //INSERT
       
//        Book b = new Book(
//                103,
//                "NECK OF BIRD",
//                "Will Thomas",
//                "Fiction",
//                700,
//                40
//                
//        );
//
//        dao.save(b);
//
//        System.out.println("Inserted Successfully");       
        // READ ONE

//        Book e = dao.getBook(101);
//
//        if(e != null) {
//            System.out.println("ID : " + e.getId());
//            System.out.println("Name : " + e.getTitle());
//            System.out.println("Author : " + e.getAuthor());
//            System.out.println("Category: " + e.getCat());
//            System.out.println("Price : " + e.getPrice());
//            System.out.println("Copies : " + e.getCopies());
//        }
//        else {
//            System.out.println("Employee Not Found");
//        }
//
////        // READ ALL
////
//     
//        List<Book> books = dao.getAllBooks();
//
//        for(Book d: books) {
//
//            System.out.println(
//                    d.getId() + " " +
//                    d.getTitle() + " " +
//                    d.getCat() + " " +
//                    d.getPrice() + " " +
//                    d.getCopies()
//            );
//        }
////       
////        // UPDATE
////
//        dao.updateBook(
//                102,
//                800
//        );
//
//        System.out.println("Updated Successfully");
//////  
//////        // DELETE
//////        
////    
        dao.deleteBook(101);

        System.out.println("Deleted Successfully");
//       

    }
}