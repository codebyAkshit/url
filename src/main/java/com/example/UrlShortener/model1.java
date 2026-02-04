package com.example.UrlShortener;

public class model1 {


    public model1(String shortUrl) {
    }

    public static class UrlResponse {
        private String shortUrl;

        public UrlResponse(String shortUrl) {
            this.shortUrl = shortUrl;
        }

        public String getShortUrl() {
            return shortUrl;
        }
    }

}
