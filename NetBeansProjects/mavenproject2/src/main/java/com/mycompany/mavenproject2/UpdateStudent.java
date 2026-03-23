/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject2;

import com.mongodb.client.MongoCollection;
import static com.mongodb.client.model.Filters.eq;
import static com.mongodb.client.model.Updates.set;
import org.bson.Document;

/**
 *
 * @author MSIS
 */
public class UpdateStudent {
    public static void updateStudent(){
        MongoCollection<Document> collection = MongoConnection.getDatabase().getCollection("students");
        
        collection.updateOne(eq("_id", 101), set("marks", 90));
        System.out.println("Student updated successfully");
    }
}
