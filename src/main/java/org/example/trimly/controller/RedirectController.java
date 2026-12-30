package org.example.trimly.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.example.trimly.service.UrlAnalyticsService;
import org.example.trimly.service.UrlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequiredArgsConstructor
public class RedirectController {

    @Autowired
    private UrlService urlService;

    @Autowired
    private UrlAnalyticsService  urlAnalyticsService;

    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirect(
            @PathVariable String shortCode,
            HttpServletRequest request
    ) {

        String shortUrl =
                urlService.getUrlByShortCode(shortCode);

//        ClickEvent event = eventFactory.create(
//                shortUrl.getId(),
//                request
//        );

        urlAnalyticsService.trackClick(shortCode, request);
//
//        analyticsService.recordClick(event);

        return ResponseEntity
                .status(HttpStatus.FOUND)
                .location(URI.create(shortUrl))
                .build();
    }
}
