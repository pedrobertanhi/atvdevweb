package br.senac.tads.dsw.dadospessoais.entidade;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_conhecimentos")
public class ConhecimentoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String nome;

    public ConhecimentoEntity() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
}