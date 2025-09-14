package iocode.web.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import iocode.web.app.IOBANK.entity.User;

public interface UserRepository extends JpaRepository<User, String> {

    User findByUsernameIgnoreCase(String username);

}
