package com.usuario.agendador_tarefas.controller;


import com.usuario.agendador_tarefas.business.TarefasService;
import com.usuario.agendador_tarefas.business.dto.TarefasDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class TarefasController {

    private final TarefasService tarefasService;

    @PostMapping
    public ResponseEntity<TarefasDTO> gravarTarefas(@RequestBody TarefasDTO dto,
                                                    @RequestHeader("Authorization") String token){
       return ResponseEntity.ok(
               tarefasService.gravarTarefa(token, dto));
    }

}
