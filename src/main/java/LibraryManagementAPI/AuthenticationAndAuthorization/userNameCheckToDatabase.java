package LibraryManagementAPI.AuthenticationAndAuthorization;

import LibraryManagementAPI.Entity.AuthenticationEntity;
import LibraryManagementAPI.Repository.AuthenticationRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class userNameCheckToDatabase implements UserDetailsService {
    @Autowired
    private AuthenticationRepo authenticationRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AuthenticationEntity authenticationEntity =authenticationRepo.findByusername(username);
        if(authenticationEntity ==null){
            System.out.println("user not found");
            throw new UsernameNotFoundException("user not found");
        }
        return new WrapperForDatabase(authenticationEntity);
    }
}
