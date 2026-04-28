package Service;

import Model.UserModel;
import Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService
{
    @Autowired
    private UserRepo userRepo;
    UserModel userService;
    public UserModel savemodel(UserModel user)
    {
        userRepo.save(user);
        return user;
    }
}
