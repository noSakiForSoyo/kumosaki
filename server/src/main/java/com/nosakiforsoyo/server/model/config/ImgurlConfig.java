package com.nosakiforsoyo.server.model.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "imgurl")
public class ImgurlConfig {
    private String uid;
    private String token;
    private Api api = new Api();

    @Data
    public static class Api {
        private String url;
    }
}
