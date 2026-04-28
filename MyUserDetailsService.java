package Service;

import Model.UserModel;
import Model.UserPrincipal;
import Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService
{
    @Autowired
    private UserRepo repo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserModel user = repo.findByUsername(username);
        if (user == null) {
            System.out.println("Error 404 user not found");
            throw new UsernameNotFoundException("User not found");
        } else {
            System.out.println("User Sign-in successful");
        }

        return new UserPrincipal(user);
    }
}
