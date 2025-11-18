package com.lucasnovello.to_do_list.service;

import com.lucasnovello.to_do_list.dto.TaskRequestDTO;
import com.lucasnovello.to_do_list.dto.TaskResponseDTO;
import com.lucasnovello.to_do_list.exception.TaskNotFoundException;
import com.lucasnovello.to_do_list.mapper.TaskMapper;
import com.lucasnovello.to_do_list.model.Task;
import com.lucasnovello.to_do_list.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService{

    private final TaskRepository taskRepository;

    @Override
    public TaskResponseDTO create(TaskRequestDTO dto) {
        Task task = TaskMapper.toEntity(dto);

        Task taskSaved = taskRepository.save(task);
        return TaskMapper.toResponse(taskSaved);

    }

    @Override
    public TaskResponseDTO update(Long id, TaskRequestDTO dto) {
        Task task = taskRepository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));

        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());

        Task taskUpdated = taskRepository.save(task);
        return TaskMapper.toResponse(taskUpdated);

    }

    @Override
    public void delete(Long id) {
        if (!taskRepository.existsById(id)) {
            throw new TaskNotFoundException(id);
        }
        taskRepository.deleteById(id);
    }

    @Override
    public TaskResponseDTO findById(Long id) {
        Task task = taskRepository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));

        return TaskMapper.toResponse(task);
    }

    @Override
    public List<TaskResponseDTO> findAll() {
        return taskRepository.findAll()
                .stream()
                .map(TaskMapper::toResponse)
                .toList();
    }
}
