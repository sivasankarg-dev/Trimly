package org.example.trimly.entity;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class UrlPatchRequest {

    @NotNull(message = "Url can't be null")
    @NotEmpty(message = "Url can't be empty")
    private String originalUrl;

    private String customUrlName;

    private Boolean isActive;
}
