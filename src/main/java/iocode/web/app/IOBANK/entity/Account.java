package iocode.web.app.IOBANK.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder 
public class Account { 

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String accountId;

    private Double balance;
    private String accountName;


    @Column(unique= true, nullable= false)
    private long accountNumber;

    
    private String currency;
    private String code;
    private String label;
    private char symbol;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @ManyToOne
    @JoinColumn(name = "owner_id")
    private User owner;

    @OneToMany(mappedBy = "account", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Transaction> transactions;
}