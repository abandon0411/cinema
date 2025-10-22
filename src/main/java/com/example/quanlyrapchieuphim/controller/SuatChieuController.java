package com.example.quanlyrapchieuphim.controller;

import com.example.quanlyrapchieuphim.bussinessObject.dto.SuatChieuDto;
import com.example.quanlyrapchieuphim.service.SuatChieuService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/suat-chieu")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class SuatChieuController {

    private final SuatChieuService suatChieuService;

    @GetMapping
    public ResponseEntity<List<SuatChieuDto>> getAll() {
        return ResponseEntity.ok(suatChieuService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SuatChieuDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(suatChieuService.getById(id));
    }

    @PostMapping
    public ResponseEntity<SuatChieuDto> create(@Valid @RequestBody SuatChieuDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(suatChieuService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SuatChieuDto> update(@PathVariable Long id, @Valid @RequestBody SuatChieuDto dto) {
        return ResponseEntity.ok(suatChieuService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        suatChieuService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
