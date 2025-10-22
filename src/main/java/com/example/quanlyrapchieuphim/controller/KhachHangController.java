package com.example.quanlyrapchieuphim.controller;

import com.example.quanlyrapchieuphim.bussinessObject.dto.KhachHangDto;
import com.example.quanlyrapchieuphim.service.KhachHangService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/khach-hang")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class KhachHangController {

    private final KhachHangService khachHangService;

    @GetMapping
    public ResponseEntity<List<KhachHangDto>> getAll() {
        return ResponseEntity.ok(khachHangService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<KhachHangDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(khachHangService.getById(id));
    }

    @PostMapping
    public ResponseEntity<KhachHangDto> create(@Valid @RequestBody KhachHangDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(khachHangService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<KhachHangDto> update(@PathVariable Long id, @Valid @RequestBody KhachHangDto dto) {
        return ResponseEntity.ok(khachHangService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        khachHangService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
