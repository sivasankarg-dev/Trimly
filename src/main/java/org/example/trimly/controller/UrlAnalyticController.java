package org.example.trimly.controller;

import org.example.trimly.repository.UrlAnalyticsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/analytics")
public class UrlAnalyticController {

    @Autowired
    UrlAnalyticsRepository urlAnalyticsRepository;

    @GetMapping("/{urlId}")
    public Map<String, Object> getAnalytics(
            @PathVariable Long urlId
    ) {

        long totalClicks =
                urlAnalyticsRepository.countByShortUrlId(urlId);

        return Map.of(
                "totalClicks", totalClicks
        );
    }
}
