package org.example.trimly.service;

import jakarta.transaction.Transactional;
import org.example.trimly.entity.Url;
import org.example.trimly.entity.UrlPatchRequest;
import org.example.trimly.repository.UrlRepository;
import org.example.trimly.util.Base62Encoder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import javax.swing.text.html.Option;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class UrlService {

    @Autowired
    private UrlRepository urlRepository;

    public Url create(@RequestBody Url url) {
        Url urlObj = urlRepository.saveAndFlush(url);
        String shortCode = Base62Encoder.encode(urlObj.getId());
        urlObj.setShortUrl(shortCode);
        return urlRepository.save(urlObj);

    }

    @Cacheable(value = "url",key = "#p0")
    public String getUrlByShortCode(String shortUrl) {

        Url url = urlRepository
                .findByShortUrl(shortUrl)
                .orElseThrow(() ->
                        new RuntimeException("URL not found")
                );

        return url.getOriginalUrl();
    }


    @Cacheable(value = "url",key = "#p0")
    public Url getUrlById(Long id){

        return urlRepository.findById(id).orElse(null);
    }

    @Transactional
    @CacheEvict(value = "url",key = "#p0")
    public String deleteUrlById(Long id) {
        Url url = getUrlById(id);
        if(url != null){
            urlRepository.delete(url);
            return "url deleted";
        }
        return "Url not found";
    }

    @CachePut(value = "url",key = "#p0")
    public Url updateUrlById(Long id,  UrlPatchRequest url) {
        Url urlObj = getUrlById(id);
        if(urlObj != null){
            urlObj.setModifiedTime(LocalDateTime.now());
            urlObj.setOriginalUrl(url.getOriginalUrl());
            urlObj.setCustomUrlName(url.getCustomUrlName());
            if(url.getIsActive() != null){
                urlObj.setIsActive(url.getIsActive());
            }
            return urlRepository.save(urlObj);
        }
        return null;
    }

    @Cacheable(value = "url",key = "#p0")
    public List<Url> getAllUrls() {
        return urlRepository.findAll();
    }
}
