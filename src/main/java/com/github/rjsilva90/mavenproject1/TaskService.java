/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.github.rjsilva90.mavenproject1;

import jakarta.data.Limit;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author rjsilva
 */
@ApplicationScoped
public class TaskService implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private TaskRepository taskRepository;

    @Transactional
    public Task salvar(Task task) {
        validarTask(task);
        return taskRepository.save(task);
    }

    @Transactional
    public void excluir(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("O ID da tarefa não pode ser nulo para exclusão.");
        }
        taskRepository.deleteById(id);
    }

    public Optional<Task> buscarPorId(Long id) {
        if (id == null) {
            return Optional.empty();
        }
        return taskRepository.findById(id);
    }

    public List<Task> buscarPorTitulo(String termo) {
        if (termo == null || termo.trim().isEmpty()) {
            return Collections.emptyList();
        }
        String filtro = "%" + termo.trim() + "%";
        return taskRepository.buscarPorTitulo(filtro, Limit.of(15));
    }

    public List<Task> listarTodas() {
        return taskRepository.listarTodas();
    }
    
    public List<Task> findByStatus(String status) {
        return taskRepository.findByStatus(status);
    }

    private void validarTask(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Os dados da tarefa não foram informados.");
        }

        if (task.getTitulo() == null || task.getTitulo().trim().isEmpty()) {
            throw new IllegalArgumentException("O título da tarefa é obrigatório.");
        }

        // Exemplo de regra de negócio: impedir prazo retroativo ao criar uma nova tarefa
        if (task.getId() == null && task.getPrazo() != null && task.getPrazo().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("O prazo de uma nova tarefa não pode ser anterior à data atual.");
        }

        // Garante valores padrão caso venham nulos da tela
        if (task.getStatus() == null || task.getStatus().isBlank()) {
            task.setStatus("PENDENTE");
        }

        if (task.getPrioridade() == null || task.getPrioridade().isBlank()) {
            task.setPrioridade("MEDIA");
        }
    }
}
