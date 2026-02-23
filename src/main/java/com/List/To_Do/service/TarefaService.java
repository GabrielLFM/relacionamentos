package com.List.To_Do.service;

import com.List.To_Do.entities.Usuario;
import com.List.To_Do.repository.TarefaRepository;
import com.List.To_Do.dto.TarefaDTO;
import com.List.To_Do.entities.Tarefa;
import com.List.To_Do.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class TarefaService {

    private final TarefaRepository tarefaRepository;
    private final UsuarioRepository usuarioRepository;

    public TarefaService(TarefaRepository tarefaRepository, UsuarioRepository usuarioRepository) {
        this.tarefaRepository = tarefaRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public String criarTarefa(TarefaDTO dto) {

        Optional<Usuario> usuariotask = usuarioRepository.findById(dto.getUsuario_id());
        if (usuariotask.isEmpty()) {
            return "Usuário não encontrado.";
        }

        Usuario usuarioid = usuariotask.get();

        Tarefa task = new Tarefa(usuarioid, dto.getNome(), dto.getDescricao(), dto.getDtFim(), dto.getDtInicio(), dto.getStatus());
        tarefaRepository.save(task);
        TarefaDTO tarefa =new TarefaDTO(task);
        return null;
    }

    public List<Tarefa> listarTarefas() {
        return tarefaRepository.findAll();
    }

    public Tarefa buscarPorId(long id) {
        return tarefaRepository.findById(id).get();
    }

    public void atualizarTarefa(long id, TarefaDTO dto) {
        Tarefa tarefa = buscarPorId(id);
        tarefa.setNome(dto.getNome());
        tarefa.setDescricao(dto.getDescricao());
        tarefaRepository.save(tarefa);
    }




}

