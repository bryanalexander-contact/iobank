package iocode.web.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import iocode.web.app.IOBANK.entity.Account;

public interface AccountRepository extends JpaRepository<Account, String> {

}
