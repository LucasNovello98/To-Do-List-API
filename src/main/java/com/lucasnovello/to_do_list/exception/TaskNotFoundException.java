package com.lucasnovello.to_do_list.exception;

public class TaskNotFoundException extends RuntimeException{

    public TaskNotFoundException(Long id) {
        super("No se encontró la tarea con ID: " + id);
    }

    public TaskNotFoundException(String message) {
        super(message);
    }

}
