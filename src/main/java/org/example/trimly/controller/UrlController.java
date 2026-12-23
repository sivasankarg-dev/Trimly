package org.example.trimly.controller;


import org.example.trimly.entity.Url;
import org.example.trimly.service.UrlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URL;
import java.util.List;

@RestController
@RequestMapping("/url")
public class UrlController {

    @Autowired
    private UrlService urlService;

    @PostMapping
    public ResponseEntity<Url> create(@RequestBody Url url) {
        return new ResponseEntity<>(urlService.create(url), HttpStatus.CREATED);
    }

//    @GetMapping("/{shortUrl}")
//    public ResponseEntity<Void> getUrlById(@PathVariable String shortUrl) {
//        String originalUrl = urlService.getUrlByShortCode(shortUrl);
//        return ResponseEntity.status(HttpStatus.FOUND).location(URI.create(originalUrl))
//                .build();
//    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirect(
            @PathVariable String shortCode) {

        String originalUrl =
                urlService.getUrlByShortCode(shortCode);

        return ResponseEntity
                .status(HttpStatus.FOUND)
                .location(URI.create(originalUrl))
                .build();
    }
}
