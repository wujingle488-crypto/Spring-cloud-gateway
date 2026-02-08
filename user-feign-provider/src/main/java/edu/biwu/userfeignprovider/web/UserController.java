package edu.biwu.userfeignprovider.web;


import edu.biwu.userfeignprovider.pojo.User;
import edu.biwu.userfeignprovider.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/{id}")
    public User queryById(@PathVariable("id") Long id,
                          @RequestHeader(name = "age",required = false) String age) {

        System.out.println("age=" + age);
        return userService.queryById(id);
    }
}
