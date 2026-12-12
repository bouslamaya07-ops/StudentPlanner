package ma.est.studentplanner.controller;

import java.sql.Connection;

import ma.est.studentplanner.util.DBConnection;

public class TestConnection {

    public static void main(String[] args) {

        try {
            Connection cn = DBConnection.getConnection();

            if (cn != null) {
                System.out.println("Connexion réussie !");
                cn.close();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}