package com.usuario.agendador_tarefas.business.mapper;


import com.usuario.agendador_tarefas.business.dto.TarefasDTO;
import com.usuario.agendador_tarefas.infrastructure.entity.TarefasEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TarefasConverter {

    TarefasEntity paraTarefaEntity(TarefasDTO dto);

    TarefasDTO paraTarefasDTO(TarefasEntity entity);
}
