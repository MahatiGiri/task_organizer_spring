package com.example.task_organizer.service;

import com.example.task_organizer.entity.Task;
import com.example.task_organizer.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    @Autowired
    TaskRepository taskRepository;
    public void addTask(Task task){
        taskRepository.save(task);
    }
    public Task findTaskById(int id){
        return taskRepository.findById(id).orElse(null);
    }
    public List<Task> taskList(){
        return taskRepository.findAll();
    }
    public void deleteTask(int id){
        taskRepository.delete(findTaskById(id));
    }
    public void updateTask(Task task,int id){
        Task updatetask=findTaskById(id);
        if (task.getDueDate() != null) {
            updatetask.setDueDate(task.getDueDate());
        }
        updatetask.setPriority(task.getPriority());
        updatetask.setTitle(task.getTitle());
        updatetask.setStatus(task.getStatus());

        taskRepository.save(updatetask);
    }
}
