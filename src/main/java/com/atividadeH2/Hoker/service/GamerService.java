package com.atividadeH2.Hoker.service;

import com.atividadeH2.Hoker.model.Gamer;
import com.atividadeH2.Hoker.repository.GamerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GamerService {
    private final GamerRepository repository;
    public List<Gamer> listar(){ return repository.findAll();}

    public Gamer buscarPorId(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Gamer não encontrado"));

    }

    public Gamer salvar(Gamer gamer){ return repository.save(gamer);}

    public Gamer atualizar(Long id, Gamer dados){
        Gamer gamer = buscarPorId(id);
        gamer.setNickname(dados.getNickname());
        gamer.setEmail(dados.getEmail());
        gamer.setJogoFavorito(dados.getJogoFavorito());
        gamer.setNivel(dados.getNivel());

        return repository.save(gamer);
    }

    public void excluir(Long id){repository.deleteById(id);}

}
