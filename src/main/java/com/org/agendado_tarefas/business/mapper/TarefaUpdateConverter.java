package com.org.agendado_tarefas.business.mapper;


import ch.qos.logback.core.model.ComponentModel;
import com.org.agendado_tarefas.business.dto.TarefaDTO;
import com.org.agendado_tarefas.infrastructure.entity.TarefaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface TarefaUpdateConverter {

    void updateTarefas(TarefaDTO dto, @MappingTarget TarefaEntity entity);

}
