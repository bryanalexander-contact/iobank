package iocode.web.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import iocode.web.app.IOBANK.entity.Card;

public interface CardRepository extends JpaRepository<Card, String> {

}
 