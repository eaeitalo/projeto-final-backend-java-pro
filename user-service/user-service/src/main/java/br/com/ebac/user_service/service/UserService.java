package br.com.ebac.user_service.service;

import br.com.ebac.user_service.model.User;
import br.com.ebac.user_service.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    @Autowired
    private UserRepository userRepository;

    public List<User> findAll() {
        log.info("Buscando todos os usuários");
        return userRepository.findAll();
    }

    public Optional<User> findById(Long id) {
        log.info("Buscando usuario por ID: {}", id);
        return userRepository.findById(id);
    }

    public User save(User user) {
        log.info("Salvando usuario: {}", user.getUsername());
        return userRepository.save(user);
    }
}
