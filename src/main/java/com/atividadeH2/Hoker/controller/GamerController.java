package com.atividadeH2.Hoker.controller;


import com.atividadeH2.Hoker.model.Gamer;
import com.atividadeH2.Hoker.service.GamerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/gamers")
@RequiredArgsConstructor
public class GamerController {
   private final GamerService service;

   // Listar
   @GetMapping
   public List<Gamer> listar(){return service.listar();}

    // buscar
    @GetMapping("/{id}")
    public ResponseEntity<Gamer> buscar(@PathVariable Long id){
       return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping("/cadastrar")
    public ResponseEntity<Gamer> salvar(@RequestBody Gamer gamer){
       Gamer novoGamer = service.salvar(gamer);
       return ResponseEntity.ok(service.salvar(novoGamer));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> excluir (@PathVariable Long id){
       service.excluir(id);
       return ResponseEntity.noContent().build();
    }

}
