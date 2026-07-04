package com.aws.dynamodb.service;

import com.aws.dynamodb.entity.UsuarioEntity;
import com.aws.dynamodb.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public UsuarioEntity criar(UsuarioEntity usuario) {
        // Gera um ID único, já que o DynamoDB não tem auto-incremento como o SQL
        usuario.setId(UUID.randomUUID().toString());
        return repository.save(usuario);
    }

    public UsuarioEntity buscarPorId(String id) {
        UsuarioEntity usuario = repository.findById(id);
        if (usuario == null) {
            throw new IllegalArgumentException("Usuário não encontrado: " + id);
        }
        return usuario;
    }

    public List<UsuarioEntity> listarTodos() {
        return repository.findAll();
    }

    public UsuarioEntity atualizar(String id, UsuarioEntity dadosAtualizados) {
        // Confirma que existe antes de atualizar (lança exceção se não existir)
        buscarPorId(id);
        dadosAtualizados.setId(id);
        return repository.save(dadosAtualizados);
    }

    public void deletar(String id) {
        buscarPorId(id); // valida existência antes de deletar
        repository.deleteById(id);
    }
}