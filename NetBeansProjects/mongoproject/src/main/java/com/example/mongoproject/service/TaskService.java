/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.mongoproject.service;

import com.example.mongoproject.repository.TaskRepository;

import com.example.mongoproject.model.Task;

import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class TaskService {
    
    @Autowired
    private TaskRepository repository;
    
    //CRUD CREATE, READ, UPDATE, DELETE
    
    public Task addTask(Task task){
        task.setTaskId(UUID.randomUUID().toString());
        return repository.save(task);
    }
    
    public List<Task> findAllTasks(){
        return repository.findAll(); 
    }
    
    public Task getByTaskID(String taskId){
        return repository.findById(taskId).get();
    }
    
    public List<Task> getTaskBySeverity(int severity){
        return repository.findBySeverity(severity);
    }
    
    public List<Task> getTaskByAssignee(String assignee){
        return repository.getByTaskAssignee(assignee);
    }
    
    public Task updateTask(Task taskRequest){
        Task exisitingTask = repository.findById(taskRequest.getTaskId()).get();
        exisitingTask.setDescription(taskRequest.getDescription());
        exisitingTask.setSeverity(taskRequest.getSeverity());
        exisitingTask.setAssignee(taskRequest.getAssignee());
        exisitingTask.setStorypoint(taskRequest.getStorypoint());
        return repository.save(exisitingTask);  
    }
    
    public String deleteTask(String taskId){
        repository.deleteById(taskId);
        return taskId + "Deleted from the Task list";
    }
    
}
