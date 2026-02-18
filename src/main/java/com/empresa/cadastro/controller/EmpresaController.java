package com.empresa.cadastro.controller;

import com.empresa.cadastro.model.Empresa;
import com.empresa.cadastro.service.EmpresaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/empresas")
@RequiredArgsConstructor
public class EmpresaController {

    private final EmpresaService service;

    @PostMapping
    public ResponseEntity<Empresa> criarEmpresa(@RequestBody Empresa empresa){
        return ResponseEntity.status(201).body(service.criaEmpresa(empresa) );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Empresa> buscarEmpresasPorId(@PathVariable Integer id){
        return ResponseEntity.ok(service.getEmpresaById(id));
    }
    @GetMapping
    public ResponseEntity<List<Empresa>> buscarEmpresas(){
        return ResponseEntity.ok(service.buscarEmpresas());
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmpresa(@PathVariable Integer id){
        service.deleteEmpresaPorId(id);
        return ResponseEntity.ok("Empresa de Id: "+ id +" excluída com sucesso!");
    }
}
