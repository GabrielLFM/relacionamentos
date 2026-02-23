package com.List.To_Do.entities;

import com.List.To_Do.dto.TarefaDTO;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Tarefa {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)

    private long taskId;
    private String nome;
    private String descricao;
    private Status status;
    private LocalDate dtInicio;
    private LocalDate dtFim;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;


    public Tarefa(TarefaDTO dto) {
    }

    public Tarefa(Usuario usuario, LocalDate dtFim, LocalDate dtInicio, Status status, String descricao, String nome) {
        this.usuario = usuario;
        this.dtFim = dtFim;
        this.dtInicio = dtInicio;
        this.status = status;
        this.descricao = descricao;
        this.nome = nome;
    }

    public Tarefa(Usuario usuarioid, String nome, String descricao, LocalDate dtFim, LocalDate dtInicio, Status status) {
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public LocalDate getDtFim() {
        return dtFim;
    }

    public void setDtFim(LocalDate dtFim) {
        this.dtFim = dtFim;
    }

    public LocalDate getDtInicio() {
        return dtInicio;
    }

    public void setDtInicio(LocalDate dtInicio) {
        this.dtInicio = dtInicio;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public long getTaskId() {
        return taskId;
    }

    public void setTaskId(long taskId) {
        this.taskId = taskId;
    }
}
