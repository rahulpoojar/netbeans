/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.newjavaapp;

/**
 *
 * @author MSIS
 */
public class InsertStudent {
    public static void insertDocument(){
        MongoCollection<Document> collection = MongoConnection.getDatabase().getCollection("students");
        
        Document student = new Document("_id", "101").append("name")
    }
}
