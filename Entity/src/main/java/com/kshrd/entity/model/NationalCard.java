package com.kshrd.entity.model;


import jakarta.persistence.*;
import org.springframework.data.jpa.repository.EntityGraph;

@Entity
@Table(name = "national_card")
@EntityGraph
public class NationalCard {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id_card")
    private Long id;

    private String info;

    @OneToOne
    @JoinColumn(name = "user_id",
            foreignKey = @ForeignKey(name = "fk_user_national", foreignKeyDefinition = "FOREIGN KEY user_id REFERENCE user(user_id)"))
}
