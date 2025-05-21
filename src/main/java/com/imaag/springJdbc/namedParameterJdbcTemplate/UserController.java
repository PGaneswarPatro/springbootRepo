package com.imaag.springJdbc.namedParameterJdbcTemplate;

import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserRepo userRepo;

    @PostMapping()
    public String createUser(@RequestBody Users users) {
        userRepo.insertUser(users);
        return "user added...";
    }

    @GetMapping()
    public List<Users> getUsers() {
        return userRepo.getAllUsers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        Users user = userRepo.getById(id);

        if (user == null) {
            return ResponseEntity
                    .status(404)
                    .body("No user found with id: " + id);
        }
        return ResponseEntity.ok(user);

    }
}
