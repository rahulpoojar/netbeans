/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.api;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

/**
 *
 * @author MSIS
 */
@Path("/products")
public class ProductResource {
     // 🔹 GET All Products
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Products> getProducts() throws Exception {

        List<Products> list = new ArrayList<>();

        Connection con = DBConnection.getConnection();
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM Products");

        while (rs.next()) {
            list.add(new Products(
                rs.getInt("ProductID"),
                rs.getString("ProductName"),
                rs.getString("Category"),
                rs.getDouble("Price"),
                rs.getInt("StockQuantity")
            ));
        }

        con.close();
        return list;
    }

    // 🔹 GET Product by ID
    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Products getProduct(@PathParam("id") int id) throws Exception {

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM Products WHERE ProductID=?");
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new Products(
                rs.getInt("ProductID"),
                rs.getString("ProductName"),
                rs.getString("Category"),
                rs.getDouble("Price"),
                rs.getInt("StockQuantity")
            );
        }

        con.close();
        return null;
    }

    // 🔹 INSERT Product
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public String addProduct(Products product) throws Exception {

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO Products(ProductName,Category,Price,StockQuantity) VALUES(?,?,?,?)");

        ps.setString(1, product.getProductName());
        ps.setString(2, product.getProductCategory());
        ps.setDouble(3, product.getPrice());
        ps.setInt(4, product.getStock());
        ps.executeUpdate();

        con.close();
        return "Product Added Successfully";
    }

    // 🔹 UPDATE Product
    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    public String updateProduct(@PathParam("id") int id, Products product) throws Exception {

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
                "UPDATE Products SET ProductName=?, ProductCategory=?, Price=?, Stock=? WHERE ProductID=?");

        ps.setString(1, product.getProductName());
        ps.setString(2, product.getProductCategory());
        ps.setDouble(3, product.getPrice());
        ps.setInt(4, product.getStock());
        ps.setInt(5, id);

        ps.executeUpdate();
        con.close();

        return "Product Updated Successfully";
    }

    // 🔹 DELETE Product
    @DELETE
    @Path("/{id}")
    public String deleteProduct(@PathParam("id") int id) throws Exception {

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
                "DELETE FROM Products WHERE ProductID=?");

        ps.setInt(1, id);
        ps.executeUpdate();

        con.close();
        return "Product Deleted Successfully";
    }
}