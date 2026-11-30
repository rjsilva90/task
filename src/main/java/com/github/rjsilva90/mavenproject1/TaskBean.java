/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.github.rjsilva90.mavenproject1;

import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author rjsilva
 */
@Named
@ViewScoped
public class TaskBean implements Serializable {

    private Long taskId;
    private Task task;
    private String termoBusca;
    private List<Task> tasks;
    private List<Task> sugestoes;

    @Inject
    private TaskService taskService;

    @PostConstruct
    public void init() {
        novaTask();
        carregarTasks();
        sugestoes = new ArrayList<>();
    }

    // ================= MÉTODOS DE CARREGAMENTO E NAVEGAÇÃO =================

    public void carregarTasks() {
        this.tasks = taskService.listarTodas();
    }

    public void carregarPorId() {
        if (taskId != null) {
            this.task = taskService.buscarPorId(taskId)
                    .orElseGet(Task::new);
            if (this.task == null) {
                novaTask();
            }
        }
    }

    public String editar(Task taskSelecionada) {
        return "task?faces-redirect=true&id=" + taskSelecionada.getId();
    }

    // ================= MÉTODOS DE CRUD (task.xhtml e index.xhtml) =================

    public void novaTask() {
        this.task = new Task();
        this.termoBusca = "";
        this.sugestoes = new ArrayList<>();
    }

    public void salvar() {
        try {
            taskService.salvar(this.task);
            carregarTasks();
            this.novaTask();
            adicionarMensagem(FacesMessage.SEVERITY_INFO, "Sucesso", "Tarefa salva com sucesso!");
        } catch (Exception e) {
            adicionarMensagem(FacesMessage.SEVERITY_ERROR, "Erro", "Não foi possível salvar a tarefa: " + e.getMessage());
        }
    }

    public void excluir() {
        excluir(this.task);
        novaTask();
    }

    public void excluir(Task taskParaExcluir) {
        if (taskParaExcluir == null || taskParaExcluir.getId() == null) {
            adicionarMensagem(FacesMessage.SEVERITY_WARN, "Aviso", "Nenhuma tarefa selecionada para exclusão.");
            return;
        }

        try {
            taskService.excluir(taskParaExcluir.getId());
            if (this.task != null && taskParaExcluir.getId().equals(this.task.getId())) {
                novaTask();
            }
            carregarTasks();
            adicionarMensagem(FacesMessage.SEVERITY_INFO, "Sucesso", "Tarefa excluída com sucesso!");
        } catch (Exception e) {
            adicionarMensagem(FacesMessage.SEVERITY_ERROR, "Erro", "Erro ao excluir tarefa: " + e.getMessage());
        }
    }

    // ================= MÉTODOS DE AUTOCOMPLETE (task.xhtml) =================

    public void filtrarSugestoes() {
        if (termoBusca != null && !termoBusca.trim().isEmpty()) {
            this.sugestoes = taskService.buscarPorTitulo(termoBusca.trim());
        } else {
            this.sugestoes = new ArrayList<>();
        }
    }

    public void selecionarTask(Task taskSelecionada) {
        this.task = taskSelecionada;
        this.sugestoes = new ArrayList<>();
        this.termoBusca = "";
    }

    // ================= UTILITÁRIOS =================

    private void adicionarMensagem(FacesMessage.Severity severidade, String resumo, String detalhe) {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severidade, resumo, detalhe));
    }

    // ================= GETTERS E SETTERS =================

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public Task getTask() {
        return task;
    }

    public void setTask(Task task) {
        this.task = task;
    }

    public String getTermoBusca() {
        return termoBusca;
    }

    public void setTermoBusca(String termoBusca) {
        this.termoBusca = termoBusca;
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public void setTasks(List<Task> tasks) {
        this.tasks = tasks;
    }

    public List<Task> getSugestoes() {
        return sugestoes;
    }

    public void setSugestoes(List<Task> sugestoes) {
        this.sugestoes = sugestoes;
    }
}