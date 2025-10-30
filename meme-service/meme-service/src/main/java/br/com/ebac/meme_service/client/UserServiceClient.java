package br.com.ebac.meme_service.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class UserServiceClient {
    private static final Logger log = LoggerFactory.getLogger(UserServiceClient.class);
    private final RestTemplate restTemplate = new RestTemplate();
    private final String userServiceUrl = "http://localhost:8081";

    public boolean userExists(Long userId) {
        try {
            String url = userServiceUrl + "/users/" + userId;
            restTemplate.getForObject(url, Object.class);
            log.info("Usuário validado com sucesso: {}", userId);
            return true;
        } catch (Exception e) {
            log.error("Usuário não encontrado: {}", userId);
            return false;
        }
    }
}
