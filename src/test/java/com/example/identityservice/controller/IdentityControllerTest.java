package com.example.identityservice.controller;

import com.example.identityservice.dto.CreateIdentityRequest;
import com.example.identityservice.service.IdentityService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = IdentityController.class)
class IdentityControllerTest {

    @Autowired MockMvc mvc;
    @Autowired ObjectMapper om;

    @MockBean IdentityService service;

    @Test
    void createReturns201() throws Exception {
        when(service.create(any(CreateIdentityRequest.class))).thenAnswer(inv -> {
            var req = (CreateIdentityRequest) inv.getArgument(0);
            return new com.example.identityservice.model.Identity("id-1", req.getFirstName(), req.getLastName(), req.getEmail(), java.time.Instant.now(), java.time.Instant.now());
        });

        var req = new CreateIdentityRequest();
        req.setFirstName("Grace");
        req.setLastName("Hopper");
        req.setEmail("grace@example.com");

        mvc.perform(post("/api/v1/identities")
                .contentType(MediaType.APPLICATION_JSON)
                .content(om.writeValueAsString(req)))
           .andExpect(status().isCreated());
    }
}
