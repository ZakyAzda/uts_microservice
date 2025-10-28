package com.zaky.uts.controller;

import com.zaky.uts.dto.TransaksiDTO;
import com.zaky.uts.model.Transaksi;
import com.zaky.uts.service.TransaksiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transaksi")
public class TransaksiController {

    @Autowired
    private TransaksiService transaksiService;

    @GetMapping
    public List<Transaksi> getAllTransaksi() {
        return transaksiService.getAllTransaksi();
    }

    @GetMapping("/{id}")
    public Transaksi getTransaksiById(@PathVariable Long id) {
        return transaksiService.getTransaksiById(id);
    }

    @PostMapping
    public Transaksi createTransaksi(@RequestBody TransaksiDTO dto) {
        return transaksiService.createTransaksi(dto);
    }

    @PutMapping("/{id}")
    public Transaksi updateTransaksi(@PathVariable Long id, @RequestBody TransaksiDTO dto) {
        return transaksiService.updateTransaksi(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deleteTransaksi(@PathVariable Long id) {
        transaksiService.deleteTransaksi(id);
    }
}