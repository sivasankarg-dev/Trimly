package org.example.trimly.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Url {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true , nullable = false , length = 2048)
    private String originalUrl;

    @Column(unique = true)
    private String shortUrl;

    private LocalDateTime createdTime;

    private LocalDateTime modifiedTime;

    private Boolean isActive = true;



    @PrePersist
    public void setCreatedTime() {
        this.createdTime = LocalDateTime.now();
    }




}
