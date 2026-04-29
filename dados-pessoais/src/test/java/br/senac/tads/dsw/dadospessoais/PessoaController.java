package br.senac.tads.dsw.dadospessoais;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/pessoas")
public class PessoaController {
    private final PessoaService pessoaService;

    public PessoaController(PessoaService pessoaService) {
        this.pessoaService = pessoaService;
    }

    @GetMapping
    public List<PessoaDto> obterPessoas() {
        return pessoaService.obterPessoas();
    }

    @PostMapping
    public ResponseEntity<?> incluir(@RequestBody @Valid PessoaDto pessoa) {
        pessoaService.incluirNovo(pessoa);
        return ResponseEntity.ok().build();
    }
}