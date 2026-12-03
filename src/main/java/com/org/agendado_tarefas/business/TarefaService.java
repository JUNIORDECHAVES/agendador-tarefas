package com.org.agendado_tarefas.business;

import com.org.agendado_tarefas.business.dto.TarefaDTO;
import com.org.agendado_tarefas.business.mapper.TarefaConverter;
import com.org.agendado_tarefas.business.mapper.TarefaUpdateConverter;
import com.org.agendado_tarefas.infrastructure.entity.TarefaEntity;
import com.org.agendado_tarefas.infrastructure.enums.StatusNotificacaoEnum;
import com.org.agendado_tarefas.infrastructure.exceptions.ResourceNotFoundException;
import com.org.agendado_tarefas.infrastructure.repository.TarefaRepository;
import com.org.agendado_tarefas.infrastructure.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TarefaService {

    private final TarefaRepository tarefaRepository;
    private final TarefaConverter converter;
    private final JwtUtil jwtUtil;
    private final TarefaUpdateConverter updateConverter;

    public TarefaDTO gravarTarefa(String token, TarefaDTO dto) {
        String email = jwtUtil.extrairEmailToken(token.substring(7));
        dto.setEmailUsuario(email);
        dto.setDataCriacao(LocalDateTime.now());
        dto.setStatusNotificacaoEnum(StatusNotificacaoEnum.PENDENTE);
        TarefaEntity entity = converter.paraTarefaEntity(dto);
        System.out.println(dto);
        return converter.paraTarefaDTO(tarefaRepository.save(entity));
    }

    public List<TarefaDTO> buscaTarefasAgendadasPorPeriodo(LocalDateTime dataInicial, LocalDateTime dataFinal) {
        return converter.paraListaTarefasDTO(
                tarefaRepository.findByDataEventoBetween(dataInicial, dataFinal)
        );
    }

    public List<TarefaDTO> buscaTarefasAgendadasPorEmail(String token) {
        String email = jwtUtil.extrairEmailToken(token.substring(7));
        return converter.paraListaTarefasDTO(tarefaRepository.findByEmailUsuario(email));
    }

    public void deletaTarefaPorId(String id) {
        try {
            tarefaRepository.findById(id);

        } catch (ResourceNotFoundException e) {
            throw new RuntimeException("Erro ao deletar tarefa por id, id inexistente" + id, e.getCause());
        }
    }

    public TarefaDTO atualizaStatus(StatusNotificacaoEnum status, String id) {
        try {
            TarefaEntity entity = tarefaRepository.findById(id).orElseThrow(() ->
                    new ResourceNotFoundException("Erro ao encontrar tarefa" + id)
            );
            entity.setStatusNotificacaoEnum(status);
            return converter.paraTarefaDTO(tarefaRepository.save(entity));
        } catch (ResourceNotFoundException e) {
            throw new ResourceNotFoundException("Erro ao alterar status da tarefa", e.getCause());
        }

    }

    public TarefaDTO atualizarTarefa(TarefaDTO dto, String id) {
        try {
            TarefaEntity entity = tarefaRepository.findById(id).orElseThrow(() ->
                    new ResourceNotFoundException("Tarefa Não encontrada" + id)
            );
            updateConverter.updateTarefas(dto, entity);
            return converter.paraTarefaDTO(tarefaRepository.save(entity));
        } catch (ResourceNotFoundException e) {
            throw new ResourceNotFoundException("Erro ao alterar tarefa", e.getCause());
        }
    }

}
