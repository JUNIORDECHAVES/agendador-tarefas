package com.org.agendado_tarefas.business.mapper;

import com.org.agendado_tarefas.business.dto.TarefaDTO;
import com.org.agendado_tarefas.infrastructure.entity.TarefaEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TarefaConverter {

    TarefaEntity paraTarefaEntity(TarefaDTO dto);

    TarefaDTO paraTarefaDTO(TarefaEntity entity);
}
