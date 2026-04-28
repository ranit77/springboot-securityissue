package Controller;

import Model.UserModel;
import Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController
{
    @Autowired
    private UserService service;
    @PostMapping("register")
    public UserModel reg(@RequestBody UserModel user)
    {
        service.savemodel(user);
        return user;
    }
}
