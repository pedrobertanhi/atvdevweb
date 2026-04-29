package br.senac.tads.dsw.dadospessoais;

import org.springframework.stereotype.Service;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class PessoaService {
    private Map<String, PessoaDto> mapPessoas = new ConcurrentHashMap<>();
    private AtomicInteger contador = new AtomicInteger(0);

    public List<PessoaDto> obterPessoas() {
        return new ArrayList<>(mapPessoas.values());
    }

    public Optional<PessoaDto> obterPessoa(String username) {
        return Optional.ofNullable(mapPessoas.get(username));
    }

    public void incluirNovo(PessoaDto pessoa) {
        pessoa.setId(contador.incrementAndGet());
        mapPessoas.put(pessoa.getUsername(), pessoa);
    }
}