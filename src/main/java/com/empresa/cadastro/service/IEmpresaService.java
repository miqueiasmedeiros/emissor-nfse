package com.empresa.cadastro.service;

import com.empresa.cadastro.model.Empresa;

import java.util.List;

public interface IEmpresaService {
    public Empresa criaEmpresa(Empresa empresa);
    public Empresa getEmpresaById(Integer id);
    public List<Empresa> getAllEmpresas();
    public void deleteEmpresaPorId(Integer id);

    List<Empresa> buscarEmpresas();
}
