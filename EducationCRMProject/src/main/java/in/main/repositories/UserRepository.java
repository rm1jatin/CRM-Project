package in.main.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.main.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> 
{
	
	
}
