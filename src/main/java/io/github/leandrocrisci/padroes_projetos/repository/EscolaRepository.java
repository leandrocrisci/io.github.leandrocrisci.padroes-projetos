package io.github.leandrocrisci.padroes_projetos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import io.github.leandrocrisci.padroes_projetos.model.Escola;

public interface EscolaRepository extends JpaRepository<Escola, Long> {
}
