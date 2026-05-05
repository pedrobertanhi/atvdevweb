package br.senac.tads.dsw.dadospessoais;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.stereotype.Service;

@Service
public class MedicoService {
    private AtomicInteger contadorIds = new AtomicInteger(0);
    public Map<Integer, Medico> mapMedicos = new ConcurrentHashMap<>();

    public Optional<Medico> obterPorId(Integer id) {
        return Optional.ofNullable(mapMedicos.get(id));
    }

    public Medico incluir(Medico medico) {
        Integer novoId = contadorIds.incrementAndGet();
        medico.setId(novoId);
        mapMedicos.put(novoId, medico);
        return medico;
    }
}
