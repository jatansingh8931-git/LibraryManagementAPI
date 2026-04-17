package LibraryManagementAPI.Repository;

import LibraryManagementAPI.Entity.transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface transactionRepo extends JpaRepository<transaction,Integer> {
}
