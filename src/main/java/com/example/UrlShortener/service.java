package com.example.UrlShortener;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Random;

public class service {

    @Service
    public class UrlService {
        private static final String BASE_URL = "http://localhost:8080/";
        private static final String CHAR_SET = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        private static final int KEY_LENGTH = 6;

        private HashMap<String, String> keyToUrlMap = new HashMap<>();
        private HashMap<String, String> urlToKeyMap = new HashMap<>();
        private Random random = new Random();

        public String shortenUrl(String longUrl) {
            if (urlToKeyMap.containsKey(longUrl)) {
                return BASE_URL + urlToKeyMap.get(longUrl);
            }

            String key;
            do {
                key = generateKey();
            } while (keyToUrlMap.containsKey(key));

            keyToUrlMap.put(key, longUrl);
            urlToKeyMap.put(longUrl, key);

            return BASE_URL + key;
        }

        public String getLongUrl(String key) {
            return keyToUrlMap.get(key);
        }

        private String generateKey() {
            StringBuilder key = new StringBuilder();
            for (int i = 0; i < KEY_LENGTH; i++) {
                key.append(CHAR_SET.charAt(random.nextInt(CHAR_SET.length())));
            }
            return key.toString();
        }
    }

}
