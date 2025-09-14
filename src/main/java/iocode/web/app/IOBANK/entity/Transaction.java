package iocode.web.app.IOBANK.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String txid;

    private Double amount;
    private Double txFee;
    private String sender;
    private String receiver;
    private String status;
    private String type;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;


    //aqui se relacionara la clase card
    @ManyToOne
    @JoinColumn(name = "card_id")
    private Card card;


    //aqui se relacionara la clase user
    @ManyToOne
    @JoinColumn(name = "owner_id")
    private User owner;



    //aqui se relacionara la clase account
    @ManyToOne
    @JoinColumn(name = "account_id")
    private Account account;


}