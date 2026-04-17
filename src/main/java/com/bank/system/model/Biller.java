package com.bank.system.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "billers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Biller {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true, nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String accountNumber;
}
