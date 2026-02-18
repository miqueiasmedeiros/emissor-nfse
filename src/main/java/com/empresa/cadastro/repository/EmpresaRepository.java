package com.empresa.cadastro.repository;

import com.empresa.cadastro.model.Empresa;
import jakarta.transaction.Transactional;
import org.hibernate.sql.results.graph.collection.internal.ListInitializer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.ListCrudRepository;

import java.util.List;
import java.util.Optional;

public interface EmpresaRepository extends ListCrudRepository<Empresa, Integer> {
    @Override
    Optional<Empresa> findById(Integer id);






        public List<Empresa> findBy(Empresa empresa);

}
