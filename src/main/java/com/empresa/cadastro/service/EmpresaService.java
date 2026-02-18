package com.empresa.cadastro.service;

import com.empresa.cadastro.exceptions.NotFoundExceptionHandler;
import com.empresa.cadastro.model.Empresa;
import com.empresa.cadastro.repository.EmpresaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmpresaService implements IEmpresaService{
    private final EmpresaRepository repository;

    @Override
    public Empresa criaEmpresa(Empresa empresa) {
        return repository.save(empresa);
    }

    @Override
    public Empresa getEmpresaById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Id: " + id + " não encontrado!"));
    }

    @Override
    public List<Empresa> getAllEmpresas() {
        return List.of();
    }

    @Override
    public List<Empresa> buscarEmpresas(){
        return repository.findAll();
    }

    @Override
    public void deleteEmpresaPorId(Integer id){
        if (!repository.existsById(id)) {
           throw new RuntimeException("Não encontramos o ID "+ id + " para excluir!");
        }
        repository.deleteById(id);
    }
}
