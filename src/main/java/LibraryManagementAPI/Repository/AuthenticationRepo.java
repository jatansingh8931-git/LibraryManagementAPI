package LibraryManagementAPI.Repository;

import LibraryManagementAPI.Entity.AuthenticationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthenticationRepo extends JpaRepository<AuthenticationEntity,Integer> {
    AuthenticationEntity findByusername(String username);
}
