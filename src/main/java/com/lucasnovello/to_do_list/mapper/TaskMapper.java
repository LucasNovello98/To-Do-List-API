package com.lucasnovello.to_do_list.mapper;


import com.lucasnovello.to_do_list.dto.TaskRequestDTO;
import com.lucasnovello.to_do_list.dto.TaskResponseDTO;
import com.lucasnovello.to_do_list.model.Task;

import java.time.LocalDate;

public class TaskMapper {

    // requestDTO a entity
    public static Task toEntity(TaskRequestDTO dto) {
        return Task.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .build();
    }

    public static TaskResponseDTO toResponse(Task task) {
        return TaskResponseDTO.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .completed(task.isCompleted())
                .createdAt(task.getCreatedAt())
                .build();
    }

}
