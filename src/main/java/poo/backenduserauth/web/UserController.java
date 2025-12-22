package poo.backenduserauth.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import poo.backenduserauth.dto.UserDTO;
import poo.backenduserauth.entities.User;
import poo.backenduserauth.mappers.UserManager;
import poo.backenduserauth.repositories.UserRepository;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:4200")
public class UserController {
    @Autowired
    private final UserManager userManager;
    @Autowired
    private final UserRepository userRepository;

    public UserController(UserManager userManager, UserRepository userRepository) {
        this.userManager = userManager;
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<User> getUser() {
        return this.userRepository.findAll();
    }
    @GetMapping("/{id}")
    public User getUser(@PathVariable String id) {
        return userRepository.findById(id).orElse(null);
    }
    @PostMapping
    public User createUser(@RequestBody UserDTO userDTO) {
        User newUser = userManager.toUser(userDTO);
        return this.userRepository.save(newUser);
    }
    @PutMapping("/{id}")
    public User updateUser(@PathVariable String id, @RequestBody UserDTO userDTO) {
        User user= userManager.toUser(userDTO);
        user.setId(id);
        return this.userRepository.save(user);
    }
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable String id) {
        this.userRepository.deleteById(id);
    }
}

