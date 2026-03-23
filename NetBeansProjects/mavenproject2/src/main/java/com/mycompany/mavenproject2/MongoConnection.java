/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject2;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

/**
 *
 * @author MSIS
 */
public class MongoConnection {
     public static MongoDatabase getDatabase(){
        MongoClient client = MongoClients.create("mongodb://localhost:27017");
        return client.getDatabase("collegeDB");
    }
}
   
    
