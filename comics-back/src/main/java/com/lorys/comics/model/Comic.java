package com.lorys.comics.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "comics")
public class Comic {
  
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private String title;

    @Column(unique=true)
    private String comicSlug;

    @Column(nullable=false)
    private String imageUrl;

    @Column(columnDefinition = "TEXT")
    private String description;

    private Integer orderIndex;
    
    private LocalDate publishedAt;

    @ManyToOne
    @JoinColumn(name = "author_id", nullable=false)
    private User author;

    @ManyToOne
    @JoinColumn(name = "series_id")
    private Series series;




}
