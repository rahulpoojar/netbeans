/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.mongoproject.controller;

import com.example.mongoproject.service.TaskService;
import com.example.mongoproject.model.Task;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author MSIS
 */
@RestController
@RequestMapping("/tasks")
public class TaskController {
    @Autowired
    private TaskService service;
    
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Task CreateTask(@RequestBody Task task){
        return (Task) service.addTask(task);
    }
    
    @GetMapping
    public List<Task> getTasks(){
        return (List<Task>) service.findAllTasks();
    }
    
    @GetMapping("/{taskId}")
    public Task getTask(@PathVariable String taskId){
        return service.getByTaskID(taskId);
    }
    
    @GetMapping("/severity/{severity}")
    public List<Task> findTaskUsingSeverity(@PathVariable int severity){
        return (List<Task>) service.getTaskBySeverity(severity);
    }
    
    @GetMapping("/assignee/{assignee}")
    public List<Task> findTaskByAssignee(@PathVariable String assignee){
        return (List<Task>) service.getTaskByAssignee(assignee);
    }
    
    @PutMapping
    public Task modifyTask(@RequestBody Task task){
        return (Task) service.updateTask(task);
    }
    
    @DeleteMapping("/{taskId}")
    public String deleteTask(@PathVariable String taskId){
        return service.deleteTask(taskId);
    }
}
