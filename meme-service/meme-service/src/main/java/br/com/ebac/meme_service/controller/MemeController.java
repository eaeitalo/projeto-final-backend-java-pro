package br.com.ebac.meme_service.controller;

import br.com.ebac.meme_service.model.Meme;
import br.com.ebac.meme_service.service.MemeService;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/memes")
public class MemeController {
    private static final Logger log = LoggerFactory.getLogger(MemeController.class);

    @Autowired
    private MemeService memeService;

    private final Counter memeRequests;

    @Autowired
    public MemeController(MeterRegistry registry) {
        this.memeRequests = Counter.builder("meme_requests")
                .description("Total de requests para endpoints de memes")
                .register(registry);
    }

    @GetMapping
    public List<Meme> getAllMemes() {
        memeRequests.increment();
        log.info("Listando todos os memes");
        return memeService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Meme> getMeme(@PathVariable Long id) {
        memeRequests.increment();
        log.info("Buscando meme com ID: {}", id);
        return memeService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/random")
    public ResponseEntity<Meme> getRandomMeme() {
        memeRequests.increment();
        log.info("Solicitando meme aleatório");
        return memeService.findRandom()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Meme> createMeme(@RequestBody Meme meme) {
        memeRequests.increment();
        log.info("Tentativa de criar meme: {}", meme.getTitle());
        try {
            Meme savedMeme = memeService.save(meme);
            return ResponseEntity.ok(savedMeme);
        } catch (Exception e) {
            log.error("Erro ao criar meme: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }
}
