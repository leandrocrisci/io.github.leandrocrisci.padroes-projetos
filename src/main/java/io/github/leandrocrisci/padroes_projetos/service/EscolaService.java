package io.github.leandrocrisci.padroes_projetos.service;

import io.github.leandrocrisci.padroes_projetos.model.EnderecoEscola;
import io.github.leandrocrisci.padroes_projetos.model.EnderecoViaCep;
import io.github.leandrocrisci.padroes_projetos.model.Escola;
import io.github.leandrocrisci.padroes_projetos.repository.EnderecoEscolaRepository;
import io.github.leandrocrisci.padroes_projetos.repository.EscolaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class EscolaService {

	private final EscolaRepository escolaRepository;
	private final EnderecoEscolaRepository enderecoEscolaRepository;
	private final ViaCepService viaCepService;

	public EscolaService(EscolaRepository escolaRepository,
						 EnderecoEscolaRepository enderecoEscolaRepository,
						 ViaCepService viaCepService) {
		this.escolaRepository = escolaRepository;
		this.enderecoEscolaRepository = enderecoEscolaRepository;
		this.viaCepService = viaCepService;
	}

	public List<Escola> listarTodas() {
		return escolaRepository.findAll();
	}

	public Escola buscarPorId(Long id) {
		return escolaRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(
						HttpStatus.NOT_FOUND, "Escola nao encontrada"));
	}

	@Transactional
	public Escola cadastrar(Escola escola) {
		if (escola.getEndereco() == null || escola.getEndereco().getCep() == null) {
			throw new ResponseStatusException(
					HttpStatus.BAD_REQUEST, "Informe o CEP no endereco da escola");
		}

		String cep = escola.getEndereco().getCep().replaceAll("[^0-9]", "");
		if (!cep.matches("[0-9]{8}")) {
			throw new ResponseStatusException(
					HttpStatus.BAD_REQUEST, "O CEP deve conter 8 numeros");
		}

		Optional<EnderecoEscola> enderecoEncontrado = enderecoEscolaRepository.findById(cep);
		EnderecoEscola endereco;

		if (enderecoEncontrado.isPresent()) {
			endereco = enderecoEncontrado.get();
		} else {
			endereco = buscarEnderecoNoViaCep(cep);
			endereco = enderecoEscolaRepository.save(endereco);
		}

		escola.setEndereco(endereco);
		return escolaRepository.save(escola);
	}

	private EnderecoEscola buscarEnderecoNoViaCep(String cep) {
		EnderecoViaCep enderecoViaCep = viaCepService.consultarCep(cep);

		if (enderecoViaCep == null || enderecoViaCep.isErro()) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "CEP nao encontrado");
		}

		EnderecoEscola endereco = new EnderecoEscola();
		endereco.setCep(cep);
		endereco.setLogradouro(enderecoViaCep.getLogradouro());
		endereco.setComplemento(enderecoViaCep.getComplemento());
		endereco.setBairro(enderecoViaCep.getBairro());
		endereco.setCidade(enderecoViaCep.getLocalidade());
		endereco.setEstado(enderecoViaCep.getUf());
		return endereco;
	}
}
