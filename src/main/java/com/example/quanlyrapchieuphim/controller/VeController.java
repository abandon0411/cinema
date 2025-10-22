package com.example.quanlyrapchieuphim.controller;

import com.example.quanlyrapchieuphim.bussinessObject.dto.VeDto;
import com.example.quanlyrapchieuphim.service.VeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ve")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class VeController {

    private final VeService veService;

    @GetMapping
    public ResponseEntity<List<VeDto>> getAll() {
        return ResponseEntity.ok(veService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VeDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(veService.getById(id));
    }

    @PostMapping
    public ResponseEntity<VeDto> create(@Valid @RequestBody VeDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(veService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VeDto> update(@PathVariable Long id, @Valid @RequestBody VeDto dto) {
        return ResponseEntity.ok(veService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        veService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
