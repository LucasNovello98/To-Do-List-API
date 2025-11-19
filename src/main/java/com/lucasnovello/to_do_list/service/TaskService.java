package com.lucasnovello.to_do_list.service;

import com.lucasnovello.to_do_list.dto.TaskRequestDTO;
import com.lucasnovello.to_do_list.dto.TaskResponseDTO;

import java.util.List;

public interface TaskService {

    TaskResponseDTO create(TaskRequestDTO dto);

    TaskResponseDTO update(Long id, TaskRequestDTO dto);

    void delete(Long id);

    TaskResponseDTO findById(Long id);

    List<TaskResponseDTO> findAll();

    TaskResponseDTO markAsCompleted(Long id);

}
