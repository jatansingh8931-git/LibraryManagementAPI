package LibraryManagementAPI.Repository;

import LibraryManagementAPI.Entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepo extends JpaRepository<Member,Integer> {
    Member findByName(String name);
}
