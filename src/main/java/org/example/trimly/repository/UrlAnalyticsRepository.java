package org.example.trimly.repository;

import org.example.trimly.entity.UrlAnalytics;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UrlAnalyticsRepository extends JpaRepository<UrlAnalytics, Long> {

    long countByShortUrlId(Long urlId);

    List<UrlAnalytics> findByShortUrlId(Long urlId);
}
