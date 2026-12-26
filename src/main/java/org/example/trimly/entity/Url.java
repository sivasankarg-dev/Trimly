package org.example.trimly.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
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


    @NotNull(message = "Url can't be null")
    @NotEmpty(message = "Url can't be empty")

    @Column(unique = true , nullable = false , length = 255)
    private String originalUrl;

    @Column(unique = true)
    private String shortUrl;

    private LocalDateTime createdTime;

    private LocalDateTime modifiedTime;

    private Boolean isActive;

    @Column(length = 10, nullable = true, unique = true)
    private String customUrlName;



    @PrePersist
    public void setCreatedTime() {
        this.createdTime = LocalDateTime.now();
        this.isActive = true;
    }




}
