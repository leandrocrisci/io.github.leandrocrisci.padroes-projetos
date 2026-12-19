package io.github.leandrocrisci.padroes_projetos.service;

import io.github.leandrocrisci.padroes_projetos.model.EnderecoEscola;
import io.github.leandrocrisci.padroes_projetos.model.EnderecoViaCep;
import io.github.leandrocrisci.padroes_projetos.model.Escola;
import io.github.leandrocrisci.padroes_projetos.repository.EnderecoEscolaRepository;
import io.github.leandrocrisci.padroes_projetos.repository.EscolaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class EscolaServiceTest {

	private EscolaRepository escolaRepository;
	private EnderecoEscolaRepository enderecoRepository;
	private ViaCepService viaCepService;
	private EscolaService escolaService;

	@BeforeEach
	void configurar() {
		escolaRepository = mock(EscolaRepository.class);
		enderecoRepository = mock(EnderecoEscolaRepository.class);
		viaCepService = mock(ViaCepService.class);
		escolaService = new EscolaService(escolaRepository, enderecoRepository, viaCepService);
	}

	@Test
	void deveConsultarCepEPreencherEnderecoDaEscola() {
		Escola escola = criarEscola("01001-000");
		EnderecoViaCep resposta = new EnderecoViaCep();
		resposta.setCep("01001-000");
		resposta.setLogradouro("Praca da Se");
		resposta.setBairro("Se");
		resposta.setLocalidade("Sao Paulo");
		resposta.setUf("SP");

		when(enderecoRepository.findById("01001000")).thenReturn(Optional.empty());
		when(viaCepService.consultarCep("01001000")).thenReturn(resposta);
		when(enderecoRepository.save(any(EnderecoEscola.class)))
				.thenAnswer(invocation -> invocation.getArgument(0));
		when(escolaRepository.save(escola)).thenReturn(escola);

		Escola resultado = escolaService.cadastrar(escola);

		assertEquals("01001000", resultado.getEndereco().getCep());
		assertEquals("Praca da Se", resultado.getEndereco().getLogradouro());
		assertEquals("Sao Paulo", resultado.getEndereco().getCidade());
		assertEquals("SP", resultado.getEndereco().getEstado());
		verify(viaCepService).consultarCep("01001000");
	}

	@Test
	void deveReaproveitarEnderecoJaConsultado() {
		Escola escola = criarEscola("01001-000");
		EnderecoEscola enderecoSalvo = new EnderecoEscola();
		enderecoSalvo.setCep("01001000");
		enderecoSalvo.setCidade("Sao Paulo");

		when(enderecoRepository.findById("01001000")).thenReturn(Optional.of(enderecoSalvo));
		when(escolaRepository.save(escola)).thenReturn(escola);

		Escola resultado = escolaService.cadastrar(escola);

		assertEquals(enderecoSalvo, resultado.getEndereco());
		verify(viaCepService, never()).consultarCep(any());
	}

	@Test
	void deveRecusarCepComFormatoInvalido() {
		Escola escola = criarEscola("123");

		assertThrows(ResponseStatusException.class, () -> escolaService.cadastrar(escola));
		verify(viaCepService, never()).consultarCep(any());
	}

	private Escola criarEscola(String cep) {
		Escola escola = new Escola();
		escola.setNome("Escola Exemplo");

		EnderecoEscola endereco = new EnderecoEscola();
		endereco.setCep(cep);
		escola.setEndereco(endereco);

		return escola;
	}
}
