package controller;
import entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import repository.UserRepository;
import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
@Autowired
    private UserRepository userRepository;
//localhost:8095/user/save
@PostMapping("/save")
public User load(@RequestBody User user)
{
    userRepository.save(user);
return userRepository.findByFirstName(user.getFirstName());
}
//localhost:8095/user/all
@GetMapping("/all")
public List<User> getAll()
{
    List<User> list = userRepository.findAll();
    return list;
}
@GetMapping("/{firstName}")
public User findBy(@PathVariable String firstName)
{
    return userRepository.findByFirstName(firstName);
}
}
