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

    @Override
    public TaskResponseDTO markAsCompleted(Long id) {

        // 1. Buscar la tarea por el id. Buscar en la BD y guardar en variable local
        Task task = taskRepository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));

        //  2. Cambia el estado a true. Modificar la variable local (solo en memoria)
        task.setCompleted(true);

        // 3. Guarda en la base de datos / update la usa de variable local
        Task updatedTask = taskRepository.save(task);

        // 4. Convertir a DTO y volver
        return TaskMapper.toResponse(updatedTask);
    }

}
