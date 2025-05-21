package com.imaag.springJdbc.controller;

import com.imaag.springJdbc.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class EmpController {
    //    private EmpService empService;
//    @Autowired
//    private SpydRepo spydRepo;
//
//    @PostMapping()
//    public ResponseEntity<String> createEmp(@RequestBody TinyData td) {
//        try {
//            empService.createEmp(td);
//            return ResponseEntity.ok("created successfully...");
//
//        } catch (Exception e) {
//            System.out.println("Error create:- " + e.getMessage());
//            return null;
//        }
//    }

//    @GetMapping()
//    public List<TinyData> getAll(TinyData td) {
//        try {
//            return empService.getAll();
//        } catch (Exception e) {
//            System.out.println("Error create:- " + e.getMessage());
//            return null;
//        }
//    }

//    @PostMapping()
//    public String addEmp(@RequestBody Spyd spyd) {
//        spydRepo.insertEmp(spyd);
//        return "emp added..";
//    }

//    @GetMapping()
//    public List<Spyd> getAll() {
//        return spydRepo.getAllEmp();
//    }
//
//    @GetMapping("/{id}")
//    public Spyd getById(@PathVariable int id) {
//        return spydRepo.getById(id);
//    }
//
//    @DeleteMapping("/{id}")
//    public String deleteById(@PathVariable int id) {
//        try {
//            spydRepo.deletById(id);
//            return "Deleted.. ";
//        } catch (Exception e) {
//            System.out.println("Error:- delete" + e.getMessage());
//            return null;
//
//        }
//
//    }


}
