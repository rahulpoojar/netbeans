/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject2;
import com.mongodb.client.MongoCollection;
import org.bson.Document;

/**
 *
 * @author MSIS
 */
public class InsertStudent {
    
    public static void insertDocument(){
        
        MongoCollection<Document> collection = MongoConnection.getDatabase().getCollection("students");
        
        Document student = new Document("_id", 101).append("name", "Arjun").append("course", "java").append("marks", 85);
        
        collection.insertOne(student);
        System.out.println("Student inserted successfully");
    }
}

