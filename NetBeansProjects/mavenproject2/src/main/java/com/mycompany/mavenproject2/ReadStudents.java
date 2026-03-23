/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject2;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import org.bson.Document;

/**
 *
 * @author MSIS
 */
public class ReadStudents {
    public static void readDocuments(){
        MongoCollection<Document> collection = MongoConnection.getDatabase().getCollection("students");
        MongoCursor<Document> cursor = collection.find().iterator();
        while(cursor.hasNext()){
            Document d = cursor.next();
            System.out.println(d.toJson());
        }
     }
}
