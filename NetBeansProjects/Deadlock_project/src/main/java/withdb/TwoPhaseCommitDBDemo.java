/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package withdb;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

/**
 *
 * @author sathya.malli
 */
public class TwoPhaseCommitDBDemo {
    public static void main(String[] args) {
        
        Connection db1 = null;
        Connection db2 = null;

        try {
            // Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connections to two databases
            db1 = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/bank1", "root", "");

            db2 = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/bank2", "root", "");
            
            // ---- PHASE 1: PREPARE ----
            db1.setAutoCommit(false);
            db2.setAutoCommit(false);

            System.out.println("Phase 1: Prepare");

            PreparedStatement debit =
                    db1.prepareStatement("UPDATE account SET balance = balance - 1000 WHERE id = 1");

            PreparedStatement credit =
                    db2.prepareStatement("UPDATE account SET balance = balance + 1000 WHERE id = 1");

            int r1 = debit.executeUpdate();
            int r2 = credit.executeUpdate();
            
            // ---- PHASE 2: COMMIT / ROLLBACK ----
            if (r1 > 0 && r2 > 0) {
                System.out.println("Phase 2: Commit");
                db1.commit();
                db2.commit();
                System.out.println("Transaction committed on both databases");
            } else {
                System.out.println("Phase 2: Rollback");
                db1.rollback();
                db2.rollback();
            }

        } catch (Exception e) {
            try {
                System.out.println("Error occurred. Rolling back...");
                if (db1 != null) db1.rollback();
                if (db2 != null) db2.rollback();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        } finally {
            try {
                if (db1 != null) db1.close();
                if (db2 != null) db2.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
