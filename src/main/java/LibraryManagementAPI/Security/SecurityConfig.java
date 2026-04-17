package LibraryManagementAPI.Security;





import LibraryManagementAPI.AuthenticationAndAuthorization.passWordEncoder;
import LibraryManagementAPI.AuthenticationAndAuthorization.userNameCheckToDatabase;
import LibraryManagementAPI.Entity.AuthenticationEntity;
import LibraryManagementAPI.Repository.AuthenticationRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig  {
    @Autowired
    private userNameCheckToDatabase checkUsername;
    @Autowired
    private AuthenticationRepo authenticationRepo;
    @Autowired
    private passWordEncoder passWordEncoder;
    @Bean
    public SecurityFilterChain requestConfig(HttpSecurity http) throws  Exception{
        return http.csrf(c->c.disable())
                .authorizeHttpRequests(request->request.requestMatchers("/library/Register/Member","/library/getBook","library/checkBook").permitAll()
                        .anyRequest().authenticated())
                .httpBasic(Customizer.withDefaults())
                .build();
    }
    @Bean
    public AuthenticationProvider authenticationProvider(){
        DaoAuthenticationProvider provider=new DaoAuthenticationProvider();
        provider.setUserDetailsService(checkUsername);
        provider.setPasswordEncoder(new BCryptPasswordEncoder(12));
        return provider;
    }
    @Bean
    CommandLineRunner init(){
        return args -> {
            if(authenticationRepo.findByusername("admin")==null){
                AuthenticationEntity authenticationEntity =new AuthenticationEntity();
                authenticationEntity.setUsername("admin");
                authenticationEntity.setRole("ROLE_ADMIN");
                authenticationEntity.setPassword("admin123");
                passWordEncoder.saveEncodedPassword(authenticationEntity);
            }
        };
    }
}
