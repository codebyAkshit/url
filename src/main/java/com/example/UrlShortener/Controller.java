package com.example.UrlShortener;
import com.example.UrlShortener.service.UrlService;


import com.example.UrlShortener.model.UrlRequest;
import com.example.UrlShortener.service.UrlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@Controller
 class UrlController {
    @Autowired
    private UrlService urlService;

    @PostMapping("/shorten")
    @ResponseBody
    public model1 shortenUrl(@RequestBody UrlRequest request) {
        String shortUrl = urlService.shortenUrl(request.getLongUrl());
        return new model1(shortUrl);
    }


    @GetMapping("/{key}")
    public ResponseEntity<Void> redirect(@PathVariable String key) {
        String longUrl = urlService.getLongUrl(key);

        if (longUrl == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.status(302).location(URI.create(longUrl)).build();
    }
}

