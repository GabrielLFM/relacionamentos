package com.List.To_Do.controller;

import com.List.To_Do.entities.Usuario;
import com.List.To_Do.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.List.To_Do.dto.TarefaDTO;
import com.List.To_Do.service.TarefaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/tarefa")
public class TarefaController {

    private final TarefaService tarefaService;
    private final UsuarioService usuarioService;

    public TarefaController(TarefaService tarefaService, UsuarioService usuarioService) {
        this.tarefaService = tarefaService;
        this.usuarioService = usuarioService;
    }

    @PostMapping("/criar")
    public ResponseEntity<?> criarTarefa(@Valid @RequestBody TarefaDTO dto){
        tarefaService.criarTarefa(dto);
        return ResponseEntity.ok("Tarefa Criada com Sucesso!");
    }

    @GetMapping
    public ResponseEntity<?> listarTarefas() {
        return ResponseEntity.ok(tarefaService.listarTarefas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable long taskId) {
        return ResponseEntity.ok(tarefaService.buscarPorId(taskId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizarTarefa(@PathVariable long id, @Valid @RequestBody TarefaDTO dto) {
        tarefaService.atualizarTarefa(id, dto);
        return ResponseEntity.ok("Tarefa atualizada com sucesso!");
    }
}