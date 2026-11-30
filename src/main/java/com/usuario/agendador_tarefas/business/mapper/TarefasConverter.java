package com.usuario.agendador_tarefas.business.mapper;


import com.usuario.agendador_tarefas.business.dto.TarefasDTO;
import com.usuario.agendador_tarefas.infrastructure.entity.TarefasEntity;
import org.mapstruct.Mapper;
import org.springframework.web.bind.annotation.Mapping;

import javax.crypto.spec.PSource;
import java.util.List;

@Mapper(componentModel = "spring")
public interface TarefasConverter {

    TarefasEntity paraTarefaEntity(TarefasDTO dto);

    TarefasDTO paraTarefasDTO(TarefasEntity entity);

    List<TarefasEntity> paraListaTarefasEntity(List<TarefasDTO> dtos);

    List<TarefasDTO> paraListaTarefasDTO(List<TarefasEntity> entities);
}
