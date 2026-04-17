package LibraryManagementAPI.AuthenticationAndAuthorization;


import LibraryManagementAPI.Entity.AuthenticationEntity;
import LibraryManagementAPI.Repository.AuthenticationRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class passWordEncoder {
    @Autowired
    private AuthenticationRepo repo;
    private BCryptPasswordEncoder bCryptPasswordEncoder=new BCryptPasswordEncoder(12);
    public AuthenticationEntity saveEncodedPassword(AuthenticationEntity authenticationEntity){
        authenticationEntity.setPassword(bCryptPasswordEncoder.encode(authenticationEntity.getPassword()));
        return repo.save(authenticationEntity);
    }
}
