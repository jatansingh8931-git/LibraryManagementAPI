package LibraryManagementAPI.Repository;

import LibraryManagementAPI.Entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepo extends JpaRepository<Admin,Integer> {
}
