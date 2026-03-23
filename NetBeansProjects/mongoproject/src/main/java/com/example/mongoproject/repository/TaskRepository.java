/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.example.mongoproject.repository;

import com.example.mongoproject.model.Task;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

/**
 *
 * @author MSIS
 */
public interface TaskRepository extends MongoRepository<Task, String> {
    public List<Task> findBySeverity(int severity);
    
    @Query("{assignee = ?0}")
    public List<Task> getByTaskAssignee(String assignee);
}

