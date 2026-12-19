package io.github.leandrocrisci.padroes_projetos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import io.github.leandrocrisci.padroes_projetos.model.EnderecoEscola;

public interface EnderecoEscolaRepository extends JpaRepository<EnderecoEscola, String> {
}
