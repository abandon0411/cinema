package com.example.quanlyrapchieuphim.controller;

import com.example.quanlyrapchieuphim.bussinessObject.dto.GheDto;
import com.example.quanlyrapchieuphim.service.GheService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ghe")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class GheController {

    private final GheService gheService;

    @GetMapping
    public ResponseEntity<List<GheDto>> getAll() {
        return ResponseEntity.ok(gheService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GheDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(gheService.getById(id));
    }

    @PostMapping
    public ResponseEntity<GheDto> create(@Valid @RequestBody GheDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(gheService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GheDto> update(@PathVariable Long id, @Valid @RequestBody GheDto dto) {
        return ResponseEntity.ok(gheService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        gheService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
