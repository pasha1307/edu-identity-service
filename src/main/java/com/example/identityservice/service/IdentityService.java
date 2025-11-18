package com.example.identityservice.service;

import com.example.identityservice.dto.CreateIdentityRequest;
import com.example.identityservice.dto.UpdateIdentityRequest;
import com.example.identityservice.exception.NotFoundException;
import com.example.identityservice.model.Identity;
import com.example.identityservice.repository.IdentityRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class IdentityService {
    private static final Logger log = LoggerFactory.getLogger(IdentityService.class);

    private final IdentityRepository repo;

    // ✅ Spring injects the JPA repository
    public IdentityService(IdentityRepository repo) {
        this.repo = repo;
    }

    public List<Identity> list() {
        return repo.findAll();
    }

    public Identity get(String id) {
        return repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Identity %s not found".formatted(id)));
    }

    public Identity create(CreateIdentityRequest req) {
        var now = Instant.now();

        if (repo.existsByEmail(req.getEmail())) {
            throw new IllegalArgumentException("Email already in use: " + req.getEmail());
        }

        var identity = new Identity(
                UUID.randomUUID().toString(),
                req.getFirstName(),
                req.getLastName(),
                req.getEmail(),
                now,
                now);
        repo.save(identity);
        log.info("Created identity id={}", identity.getId());
        return identity;
    }

    public Identity update(String id, UpdateIdentityRequest req) {
        var existing = get(id);
        existing.setFirstName(req.getFirstName());
        existing.setLastName(req.getLastName());
        existing.setEmail(req.getEmail());
        existing.setUpdatedAt(Instant.now());
        repo.save(existing);
        log.info("Updated identity id={}", id);
        return existing;
    }

    public void delete(String id) {
        if (!repo.existsById(id)) {
            throw new NotFoundException("Identity %s not found".formatted(id));
        }
        repo.deleteById(id);
        log.info("Deleted identity id={}", id); // ✅ Logging the deletion
    }
}
