package com.lorys.comics.model;

import java.util.ArrayList;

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
@Table(name = "series")
public class Series {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    

    @Column(nullable=false)
    private String title;

    @Column(unique=true)
    private String seriesSlug;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String coverUrl;

    private String genre;
    @OneToMany(mappedBy= "series", cascade= jakarta.persistence.CascadeType.ALL, orphanRemoval = true)
    private java.util.List<Comic> comics = new ArrayList<>();
}
