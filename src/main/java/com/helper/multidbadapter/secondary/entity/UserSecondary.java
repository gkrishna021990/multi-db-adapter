package com.helper.multidbadapter.secondary.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users_secondary")
public class UserSecondary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email;

    private String fullName;
}
