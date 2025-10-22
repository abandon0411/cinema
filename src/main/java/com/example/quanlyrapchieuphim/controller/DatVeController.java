package com.example.quanlyrapchieuphim.controller;

import com.example.quanlyrapchieuphim.bussinessObject.dto.DatVeDto;
import com.example.quanlyrapchieuphim.service.DatVeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dat-ve")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class DatVeController {

    private final DatVeService datVeService;

    @GetMapping
    public ResponseEntity<List<DatVeDto>> getAll() {
        return ResponseEntity.ok(datVeService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DatVeDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(datVeService.getById(id));
    }

    @PostMapping
    public ResponseEntity<DatVeDto> create(@Valid @RequestBody DatVeDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(datVeService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DatVeDto> update(@PathVariable Long id, @Valid @RequestBody DatVeDto dto) {
        return ResponseEntity.ok(datVeService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        datVeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
