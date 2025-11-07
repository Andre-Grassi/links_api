package com.github.andre_grassi.links_api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.github.andre_grassi.links_api.model.Link;
import com.github.andre_grassi.links_api.repository.LinkRepository;

import java.util.List;

@RestController
@RequestMapping("/api/links")
public class LinkController {
    @Autowired
    private LinkRepository linkRepository;

    // Create
    @PostMapping
    public Link createLink(@RequestBody Link link) {
        return linkRepository.save(link);
    }

    // Read all
    @GetMapping
    public List<Link> getAllLinks() {
        return linkRepository.findAll();
    }

    // Read by ID
    @GetMapping("/{id}")
    public ResponseEntity<Link> getLinkById(@PathVariable Long id) {
        return linkRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<Link> updateLink(@PathVariable Long id, @RequestBody Link linkDetails) {
        return linkRepository.findById(id)
                .map(link -> {
                    link.setUrl(linkDetails.getUrl());
                    link.setDescription(linkDetails.getDescription());
                    link.setTitle(linkDetails.getTitle());
                    Link updatedLink = linkRepository.save(link);
                    return ResponseEntity.ok(updatedLink);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLink(@PathVariable Long id) {
        return linkRepository.findById(id)
                .map(link -> {
                    linkRepository.delete(link);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
