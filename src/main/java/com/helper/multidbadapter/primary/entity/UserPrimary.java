package com.helper.multidbadapter.primary.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users_primary")
public class UserPrimary {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
}

