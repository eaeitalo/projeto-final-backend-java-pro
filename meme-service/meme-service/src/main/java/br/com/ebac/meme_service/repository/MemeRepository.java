package br.com.ebac.meme_service.repository;

import br.com.ebac.meme_service.model.Meme;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MemeRepository extends JpaRepository<Meme, Long> {
    @Query(value = "SELECT * FROM memes ORDER BY RAND() LIMIT 1", nativeQuery = true)
    Optional<Meme> findRandomMeme();
}
