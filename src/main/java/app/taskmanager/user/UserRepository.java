package app.taskmanager.user;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<Users,Long> {

    List<Users> findByUserName(String userName);
}
