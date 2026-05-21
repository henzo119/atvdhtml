package com.example.atv_mysql_front_end.service;


import com.example.atv_mysql_front_end.model.usuario;
import com.example.atv_mysql_front_end.repository.usuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class usuarioService {

    private final usuarioRepository repository;

    public List<usuario> listar(){
        return repository.findAll();
    }

    public  usuario buscar(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario não encontrado"));
    }

    public  usuario salvar(usuario usuarioo){
        return repository.save(usuarioo);
    }

    public  usuario att(Long id,usuario dados){
        usuario usuarioo = buscar(id);
        usuarioo.setNome(dados.getNome());
        usuarioo.setNivel(dados.getNivel());
        usuarioo.setEmail(dados.getEmail());
        usuarioo.setJogo_fav(dados.getJogo_fav());
        usuarioo.setNickname(dados.getNickname());
        return repository.save(usuarioo);
    }

    public void  excluir(Long id){
        repository.deleteById(id);
    }
}
