package org.example.trimly.service;

import jakarta.servlet.http.HttpServletRequest;
import org.example.trimly.entity.UrlAnalytics;
import org.example.trimly.repository.UrlAnalyticsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UrlAnalyticsService {

    @Autowired
    private UrlAnalyticsRepository urlAnalyticsRepository;

    public void trackClick(
            String urlId,
            HttpServletRequest request
    ) {

        String userAgent = request.getHeader("User-Agent");

        String browser = "Other";

        if (userAgent != null && userAgent.contains("Chrome")) {
            browser = "Chrome";
        } else if (userAgent != null && userAgent.contains("Firefox")) {
            browser = "Firefox";
        }

        String device = userAgent != null
                && userAgent.toLowerCase().contains("mobile")
                ? "Mobile" : "Desktop";

        String referrer = request.getHeader("Referer");

        UrlAnalytics event = UrlAnalytics.builder()
                .shortUrlId(urlId)
                .clickedAt(LocalDateTime.now())
                .browser(browser)
                .deviceType(device)
                .referrer(referrer != null ? referrer : "Direct")
                .build();

        urlAnalyticsRepository.save(event);
    }
}
