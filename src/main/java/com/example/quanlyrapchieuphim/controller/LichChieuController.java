package com.example.quanlyrapchieuphim.controller;

import com.example.quanlyrapchieuphim.bussinessObject.dto.LichChieuDto;
import com.example.quanlyrapchieuphim.service.LichChieuService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lich-chieu")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class LichChieuController {

    private final LichChieuService lichChieuService;

    @GetMapping
    public ResponseEntity<List<LichChieuDto>> getAll() {
        return ResponseEntity.ok(lichChieuService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LichChieuDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(lichChieuService.getById(id));
    }

    @PostMapping
    public ResponseEntity<LichChieuDto> create(@Valid @RequestBody LichChieuDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(lichChieuService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LichChieuDto> update(@PathVariable Long id, @Valid @RequestBody LichChieuDto dto) {
        return ResponseEntity.ok(lichChieuService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        lichChieuService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
