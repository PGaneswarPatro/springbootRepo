//package com.imaag.springJdbc.simpleJdbcInsert;
//
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.jdbc.core.JdbcTemplate;
//import org.springframework.stereotype.Component;
//
//import javax.sql.DataSource;
//import java.util.Scanner;
//
//@Component
//public class CommandLineAppStartupRunner implements CommandLineRunner {
//    private DataSource dataSource;
//
//    public CommandLineAppStartupRunner(DataSource dataSource) {
//        this.dataSource = dataSource;
//    }
//
//    @Override
//    public void run(String... args) {
//        System.out.println("Enter the emp details:-");
//        Scanner in = new Scanner(System.in);
//        System.out.println("Enter the emp name:- ");
//        String name = in.nextLine();
//        System.out.println("Enter the emp dept:- ");
//        String dept = in.nextLine();
//
//        System.out.println("simple jdbc start....");
//        EmployeeDAO empDao = new EmployeeDAO(dataSource, new JdbcTemplate(dataSource));
//        Employee e1 = new Employee(name, dept);
//
//        int generatedId = empDao.insert(e1);
////        System.out.println("Inserted emp id:- " + e1.getId());
////        System.out.println("simple jdbc end....");
//
////        String empName = empDao.getEmployeeName(generatedId);
////        System.out.println("emp name:- " + empName);
//
//
//    }
//}
