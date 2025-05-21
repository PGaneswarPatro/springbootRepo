//package com.imaag.springJdbc.model;
//
//
//import jakarta.persistence.*;
//import org.springframework.context.annotation.Scope;
//import org.springframework.stereotype.Component;
//
//@Component
//@Entity
//public class TinyData {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @Column(name = "EmpName")
//    private String name;
//
//    @Column(name = "EmpTech")
//    private String tech;
//
//
//    public Long getId() {
//        return id;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public String getTech() {
//        return tech;
//    }
//
//    public void setTech(String tech) {
//        this.tech = tech;
//    }
//
//    @Override
//    public String toString() {
//        return "TinyData{" +
//                "id=" + id +
//                ", name='" + name + '\'' +
//                ", tech='" + tech + '\'' +
//                '}';
//    }
//}
