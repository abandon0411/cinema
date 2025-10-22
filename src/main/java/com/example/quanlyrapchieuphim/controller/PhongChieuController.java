package com.example.quanlyrapchieuphim.controller;

import com.example.quanlyrapchieuphim.bussinessObject.dto.PhongChieuDto;
import com.example.quanlyrapchieuphim.service.PhongChieuService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/phong-chieu")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class PhongChieuController {

    private final PhongChieuService phongChieuService;

    @GetMapping
    public ResponseEntity<List<PhongChieuDto>> getAll() {
        return ResponseEntity.ok(phongChieuService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PhongChieuDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(phongChieuService.getById(id));
    }

    @PostMapping
    public ResponseEntity<PhongChieuDto> create(@Valid @RequestBody PhongChieuDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(phongChieuService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PhongChieuDto> update(@PathVariable Long id, @Valid @RequestBody PhongChieuDto dto) {
        return ResponseEntity.ok(phongChieuService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        phongChieuService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
