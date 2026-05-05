package br.senac.tads.dsw.dadospessoais;

import java.net.URI;
import java.util.Optional;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/api/medicos")
public class MedicoController {
    private final MedicoService medicoService;

    public MedicoController(MedicoService medicoService) {
        this.medicoService = medicoService;
    }

    @GetMapping("/{id}")
    public Medico obterPorId(@PathVariable Integer id) {
        Optional<Medico> optMedico = medicoService.obterPorId(id);
        if (optMedico.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Médico não encontrado");
        }
        return optMedico.get();
    }

    @PostMapping
    public ResponseEntity<?> incluir(@Valid @RequestBody Medico medico) {
        Medico medicoCriado = medicoService.incluir(medico);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(medicoCriado.getId()).toUri();
        return ResponseEntity.status(HttpStatus.CREATED).location(uri).body(medicoCriado);
    }
}
