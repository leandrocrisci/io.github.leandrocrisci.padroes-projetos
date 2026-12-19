package io.github.leandrocrisci.padroes_projetos.controller;

import jakarta.validation.Valid;
import io.github.leandrocrisci.padroes_projetos.model.Escola;
import io.github.leandrocrisci.padroes_projetos.service.EscolaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/escolas")
public class EscolaController {

	private final EscolaService escolaService;

	public EscolaController(EscolaService escolaService) {
		this.escolaService = escolaService;
	}

	@GetMapping
	public List<Escola> listarTodas() {
		return escolaService.listarTodas();
	}

	@GetMapping("/{id}")
	public Escola buscarPorId(@PathVariable Long id) {
		return escolaService.buscarPorId(id);
	}

	@PostMapping
	public ResponseEntity<Escola> cadastrar(@Valid @RequestBody Escola escola) {
		Escola escolaSalva = escolaService.cadastrar(escola);
		return ResponseEntity.status(HttpStatus.CREATED).body(escolaSalva);
	}
}
