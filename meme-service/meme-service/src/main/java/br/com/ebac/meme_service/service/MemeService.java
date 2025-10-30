package br.com.ebac.meme_service.service;

import br.com.ebac.meme_service.client.UserServiceClient;
import br.com.ebac.meme_service.model.Meme;
import br.com.ebac.meme_service.repository.MemeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MemeService {
    private static final Logger log = LoggerFactory.getLogger(MemeService.class);

    @Autowired
    private MemeRepository memeRepository;

    @Autowired
    private UserServiceClient userServiceClient;

    public List<Meme> findAll() {
        log.info("Buscando todos os memes");
        return memeRepository.findAll();
    }

    public Optional<Meme> findById(Long id) {
        log.info("Buscando meme por ID: {}", id);
        return memeRepository.findById(id);
    }

    public Optional<Meme> findRandom() {
        log.info("Buscando meme aleatório");
        return memeRepository.findRandomMeme();
    }

    public Meme save(Meme meme) {
        if (!userServiceClient.userExists(meme.getUserId())) {
            log.error("Tentativa de criar meme com usuário inválido: {}", meme.getUserId());
            throw new RuntimeException("Usuário não encontrado");
        }
        log.info("Salvando meme: {} para usuário: {}", meme.getTitle(), meme.getUserId());
        return memeRepository.save(meme);
    }
}