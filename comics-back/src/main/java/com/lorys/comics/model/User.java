package com.lorys.comics.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    

    @Column(nullable=false, unique=true)
        private String email;

    @Column(nullable=false)
    private String passwordHash;

    @OneToMany(mappedBy= "author", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Comic> comics = new ArrayList<>();

    public enum Role {
        USER, ADMIN
    }
    
}
