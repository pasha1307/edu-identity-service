package com.example.identityservice.controller;

import com.example.identityservice.dto.CreateIdentityRequest;
import com.example.identityservice.dto.UpdateIdentityRequest;
import com.example.identityservice.model.Identity;
import com.example.identityservice.service.IdentityService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/identities")
public class IdentityController {
    private final IdentityService service;

    public IdentityController(IdentityService service) { this.service = service; }

    @GetMapping
    public List<Identity> list() { return service.list(); }

    @GetMapping("/{id}")
    public Identity get(@PathVariable String id) { return service.get(id); }

    @PostMapping
    public ResponseEntity<Identity> create(@RequestBody @Valid CreateIdentityRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req));
    }

    @PutMapping("/{id}")
    public Identity update(@PathVariable String id, @RequestBody @Valid UpdateIdentityRequest req) {
        return service.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) { service.delete(id); }
}
