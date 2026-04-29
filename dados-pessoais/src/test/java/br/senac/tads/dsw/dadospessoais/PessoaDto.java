package br.senac.tads.dsw.dadospessoais;

import java.time.LocalDate;
import java.util.List;
import jakarta.validation.constraints.*;

public class PessoaDto {
    private Integer id;

    @NotBlank @Size(min = 2, max = 32)
    private String username;

    @NotBlank @Size(min = 1, max = 100)
    private String nome;

    @NotBlank @Email
    private String email;

    @NotNull @PastOrPresent
    private LocalDate dataNascimento;

    @NotBlank @Size(min = 8)
    private String senha;

    private String senhaRepeticao;

    @Size(min = 1, message = "Escolha pelo menos 1 conhecimento")
    private List<String> conhecimentos;

    // Construtores, Getters e Setters
    public PessoaDto() {}
    
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public LocalDate getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(LocalDate dataNascimento) { this.dataNascimento = dataNascimento; }
    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }
    public String getSenhaRepeticao() { return senhaRepeticao; }
    public void setSenhaRepeticao(String senhaRepeticao) { this.senhaRepeticao = senhaRepeticao; }
    public List<String> getConhecimentos() { return conhecimentos; }
    public void setConhecimentos(List<String> conhecimentos) { this.conhecimentos = conhecimentos; }
}