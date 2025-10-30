package br.com.ebac.user_service.controller;

import br.com.ebac.user_service.model.User;
import br.com.ebac.user_service.service.UserService;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    @Autowired
    private UserService userService;

    private final Counter userRequests;

    @Autowired
    public UserController(MeterRegistry registry) {
        this.userRequests = Counter.builder("user_requests")
                .description("Total de requests para endpoints de usuários")
                .register(registry);
    }

    @GetMapping
    public List<User> getAllUsers() {
        userRequests.increment();
        log.info("Listando todos os usuários");
        return userService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {
        userRequests.increment();
        log.info("Buscando usuário com ID: {}", id);
        return userService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        userRequests.increment();
        log.info("Criando novo usuário: {}", user.getUsername());
        return userService.save(user);
    }
}
