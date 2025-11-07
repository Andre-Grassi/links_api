package com.github.andre_grassi.links_api.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "links")
@Data
public class Link {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String url;

    @Column(nullable = true)
    private String description;

}
