package com.example.identityservice.service;

import com.example.identityservice.dto.CreateIdentityRequest;
import com.example.identityservice.dto.UpdateIdentityRequest;
import com.example.identityservice.exception.NotFoundException;
import com.example.identityservice.model.Identity;
import com.example.identityservice.repository.IdentityRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class IdentityServiceTest {

    @Mock
    private IdentityRepository repo;

    @InjectMocks
    private IdentityService svc;

    @Test
    void createAndGet() {
        var req = new CreateIdentityRequest();
        req.setFirstName("Ada");
        req.setLastName("Lovelace");
        req.setEmail("ada@example.com");

        when(repo.existsByEmail("ada@example.com")).thenReturn(false);
        when(repo.save(any(Identity.class))).thenAnswer(invocation -> {
            Identity saved = invocation.getArgument(0);
            // Mock findById to return the saved identity when queried by its ID
            when(repo.findById(saved.getId())).thenReturn(Optional.of(saved));
            return saved;
        });

        var created = svc.create(req);
        assertNotNull(created.getId());
        assertEquals("Ada", created.getFirstName());
        assertEquals("Lovelace", created.getLastName());
        assertEquals("ada@example.com", created.getEmail());

        var fetched = svc.get(created.getId());
        assertEquals("Ada", fetched.getFirstName());
    }

    @Test
    void updateAndDelete() {
        var req = new CreateIdentityRequest();
        req.setFirstName("Alan");
        req.setLastName("Turing");
        req.setEmail("alan@example.com");

        when(repo.existsByEmail("alan@example.com")).thenReturn(false);
        when(repo.save(any(Identity.class))).thenAnswer(invocation -> {
            Identity saved = invocation.getArgument(0);
            when(repo.findById(saved.getId())).thenReturn(Optional.of(saved));
            when(repo.existsById(saved.getId())).thenReturn(true);
            return saved;
        });

        var created = svc.create(req);

        var upd = new UpdateIdentityRequest();
        upd.setFirstName("Al");
        upd.setLastName("Turing");
        upd.setEmail("al@example.com");

        // Mock the updated identity
        var updatedIdentity = new Identity(created.getId(), "Al", "Turing", "al@example.com", 
                created.getCreatedAt(), Instant.now());
        when(repo.findById(created.getId())).thenReturn(Optional.of(updatedIdentity));
        when(repo.save(any(Identity.class))).thenAnswer(invocation -> invocation.getArgument(0));

        var updated = svc.update(created.getId(), upd);
        assertEquals("Al", updated.getFirstName());

        // Mock delete
        when(repo.existsById(created.getId())).thenReturn(true);
        doNothing().when(repo).deleteById(created.getId());
        when(repo.findById(created.getId())).thenReturn(Optional.empty());

        svc.delete(created.getId());
        assertThrows(NotFoundException.class, () -> svc.get(created.getId()));
    }
}
