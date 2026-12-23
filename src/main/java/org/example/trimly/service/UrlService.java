package org.example.trimly.service;

import org.example.trimly.entity.Url;
import org.example.trimly.repository.UrlRepository;
import org.example.trimly.util.Base62Encoder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import javax.swing.text.html.Option;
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

    public String getUrlByShortCode(String shortUrl) {

        Url url = urlRepository
                .findByShortUrl(shortUrl)
                .orElseThrow(() ->
                        new RuntimeException("URL not found")
                );

        return url.getOriginalUrl();
    }

}
