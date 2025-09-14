package iocode.web.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import iocode.web.app.IOBANK.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, String> {

}
