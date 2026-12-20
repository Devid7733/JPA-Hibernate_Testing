package com.kshrd.age_demo.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private int age;

    @Column(unique = true)
    private String email;

    private Boolean active = true;

    @OneToMany(mappedBy = "user")
    private List<Order> orders;

    public void addOrder(Order order) {
        orders.add(order);
        order.setUser(this);
    }
}
