package com.example.quanlyrapchieuphim.controller;

import com.example.quanlyrapchieuphim.bussinessObject.dto.PhimDto;
import com.example.quanlyrapchieuphim.service.PhimService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/phim")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class PhimController {

    private final PhimService phimService;

    @GetMapping
    public ResponseEntity<List<PhimDto>> getAll() {
        return ResponseEntity.ok(phimService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PhimDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(phimService.getById(id));
    }

    @PostMapping
    public ResponseEntity<PhimDto> create(@Valid @RequestBody PhimDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(phimService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PhimDto> update(@PathVariable Long id, @Valid @RequestBody PhimDto dto) {
        return ResponseEntity.ok(phimService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        phimService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
