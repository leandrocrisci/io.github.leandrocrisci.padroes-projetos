package io.github.leandrocrisci.padroes_projetos.service;

import io.github.leandrocrisci.padroes_projetos.model.EnderecoViaCep;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "viaCep", url = "https://viacep.com.br/ws")
public interface ViaCepService {

	@GetMapping("/{cep}/json/")
	EnderecoViaCep consultarCep(@PathVariable("cep") String cep);
}
