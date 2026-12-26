package org.example.trimly.controller;


import jakarta.validation.Valid;
import org.example.trimly.entity.Url;
import org.example.trimly.entity.UrlPatchRequest;
import org.example.trimly.service.UrlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/url")
public class UrlController {

    @Autowired
    private UrlService urlService;

    @PostMapping("/create")
    public ResponseEntity<Url> create(@Valid  @RequestBody(required = true) Url url) {
        return new ResponseEntity<>(urlService.create(url), HttpStatus.CREATED);
    }

//    @GetMapping("/{shortUrl}")
//    public ResponseEntity<Void> getUrlById(@PathVariable String shortUrl) {
//        String originalUrl = urlService.getUrlByShortCode(shortUrl);
//        return ResponseEntity.status(HttpStatus.FOUND).location(URI.create(originalUrl))
//                .build();
//    }

    @GetMapping("/redirect/{shortCode}")
    public ResponseEntity<Void> redirect(
            @PathVariable String shortCode) {

        String originalUrl =
                urlService.getUrlByShortCode(shortCode);

        return ResponseEntity
                .status(HttpStatus.FOUND)
                .location(URI.create(originalUrl))
                .build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String,Object>> deleteUrlById(@PathVariable  Long id) {
        Map<String,Object> map = new HashMap<>();
        String message = urlService.deleteUrlById(id);
        map.put("message", message);
        map.put("timestamp", LocalDateTime.now());
        map.put("status", "200");
        return new ResponseEntity<>(map, HttpStatus.OK);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Url> getUrlById(@PathVariable  Long id) {
        Url url = urlService.getUrlById(id);
        if(url == null) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(urlService.getUrlById(id), HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<Url>> getAllUrls() {
        return new ResponseEntity<>(urlService.getAllUrls(), HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Url> updateUrl(@Valid  @RequestBody UrlPatchRequest url, @PathVariable  Long id) {
        return new ResponseEntity<>(urlService.updateUrlById(id,url),HttpStatus.OK);
    }

}


