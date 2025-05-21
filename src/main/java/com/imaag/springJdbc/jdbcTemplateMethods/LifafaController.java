package com.imaag.springJdbc.jdbcTemplateMethods;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/lifafa")
public class LifafaController {

    @Autowired
    private LifafaDAO lifafaDAO;

    @PostMapping
    public ResponseEntity<?> createCafeEmp(@RequestBody LIfafa lIfafa) {
        lifafaDAO.addCafeEmp(lIfafa);
        return ResponseEntity.ok("lifafa added...");
    }

    @GetMapping("/count")
    public ResponseEntity<?> countStudent() {
        int count = lifafaDAO.countCafeEmp();
        return ResponseEntity.ok("Employee's:- " + count);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCafeEmpById(@PathVariable int id) {
        LIfafa lif = lifafaDAO.cafeGetById(id);
        return ResponseEntity.ok(lif);
    }

    @GetMapping
    public ResponseEntity<List<LIfafa>> getAllCafeEmp() {
        List<LIfafa> cafe = lifafaDAO.cafeGetAll();
        return new ResponseEntity<>(cafe, HttpStatus.OK);
    }

    @GetMapping("/map")
    public ResponseEntity<List<Map<String, Object>>> getAllCafeEmpMap() {
        return new ResponseEntity<>(lifafaDAO.cafeGetAllByMap(), HttpStatus.OK);
    }

}
