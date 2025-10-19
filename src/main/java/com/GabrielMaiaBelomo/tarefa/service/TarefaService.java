package com.GabrielMaiaBelomo.tarefa.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.GabrielMaiaBelomo.tarefa.model.Tarefa;
import com.GabrielMaiaBelomo.tarefa.repository.TarefaRepository;

@Service
public class TarefaService {
    
    @Autowired
    private TarefaRepository tarefaRepository;
    
    public List<Tarefa> findAll() {
        return tarefaRepository.findAll();
    }
    
    public Optional<Tarefa> findById(Long id) {
        return tarefaRepository.findById(id);
    }
    
    public Tarefa save(Tarefa tarefa) {
        return tarefaRepository.save(tarefa);
    }
    
    public Tarefa update(Long id, Tarefa tarefaDetails) {
        Tarefa tarefa = tarefaRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Tarefa não encontrada com id: " + id));
        
        tarefa.setNome(tarefaDetails.getNome());
        tarefa.setDataEntrega(tarefaDetails.getDataEntrega());
        tarefa.setResponsavel(tarefaDetails.getResponsavel());
        
        return tarefaRepository.save(tarefa);
    }
    
    public void deleteById(Long id) {
        tarefaRepository.deleteById(id);
    }
}