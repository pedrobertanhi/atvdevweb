package br.senac.tads.dsw.dadospessoais;

import br.senac.tads.dsw.dadospessoais.entidade.ConhecimentoEntity;
import br.senac.tads.dsw.dadospessoais.entidade.PessoaEntity;
import br.senac.tads.dsw.dadospessoais.repositorio.PessoaRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer {

    @Autowired
    private PessoaRepository pessoaRepository;

    @PostConstruct
    public void init() {
        // Criando conhecimentos
        ConhecimentoEntity java = new ConhecimentoEntity();
        java.setNome("Java");
        ConhecimentoEntity docker = new ConhecimentoEntity();
        docker.setNome("Docker");

        // Criando a pessoa
        PessoaEntity pessoa = new PessoaEntity();
        pessoa.setUsername("joao");
        pessoa.setNome("João Silva");
        pessoa.setEmail("joao@email.com");
        pessoa.setSenha("123456");

        // Adicionando os conhecimentos à pessoa
        pessoa.getConhecimentos().add(java);
        pessoa.getConhecimentos().add(docker);

        // O segredo da Questão 3: Ao salvar a pessoa, o Hibernate salva 
        // os conhecimentos automaticamente por causa do CascadeType.ALL
        pessoaRepository.save(pessoa);
    }
}