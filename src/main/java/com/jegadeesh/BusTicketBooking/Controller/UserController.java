package com.jegadeesh.BusTicketBooking.Controller;

import com.jegadeesh.BusTicketBooking.DTO.LoginRequest;
import com.jegadeesh.BusTicketBooking.Model.User;
import com.jegadeesh.BusTicketBooking.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UserController {
        @Autowired
        private UserService userService;

        @PostMapping
        public User saveUser(@RequestBody User user) {
            return userService.saveUser(user);
        }

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        User saved = userService.registerUser(user);
        saved.setPassword(null);
        return saved;
    }

    @PostMapping("/login")
    public User login(@RequestBody LoginRequest request) {
        User user = userService.loginUser(request.getEmail(), request.getPassword());
        user.setPassword(null);
        return user;
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public Optional<User> getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id,
                           @RequestBody User user) {
        return userService.updateUser(id, user);
    }

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        return userService.deleteUser(id);
    }
}

