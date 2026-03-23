/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.customer.CustomerDAO;

import com.mycompany.customer.Customer.Customer;
import com.mycompany.customer.DBUtil.DBUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author sathya.malli
 */
public class CustomerDAO {
    
    public void insert(Customer s) throws Exception {
        try (Connection con = DBUtil.getConnection()) {
            PreparedStatement ps =
                    con.prepareStatement("INSERT INTO student(name,email) VALUES (?,?)");
            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.executeUpdate();
        }
    }
    
    public void delete(Customer s) throws Exception{
        try(Connection con = DBUtil.getConnection()) {
            PreparedStatement ps =
                    con.prepareStatement("DELETE from student where name=?");
            ps.setString(1, s.getName());
            ps.executeUpdate();
        }
    }
    
    public void update(Customer s) throws Exception{
        try(Connection con = DBUtil.getConnection()) {
            PreparedStatement ps =
                    con.prepareStatement("UPDATE student SET email=? where name=?");
            ps.setString(2, s.getName());
            ps.setString(1, s.getEmail());
            ps.executeUpdate();
        }
    }

    public List<Customer> getAll() throws Exception {
        List<Customer> list = new ArrayList<>();
        try (Connection con = DBUtil.getConnection()) {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM student");
            
            while(rs.next()){
                Customer s = new Customer();
                s.setId(rs.getInt("id"));
                s.setName(rs.getString("name"));
                s.setEmail(rs.getString("email"));
                list.add(s);
            }
        }
        return list;
    }
}
