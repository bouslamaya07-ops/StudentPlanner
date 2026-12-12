package ma.est.studentplanner.controller;

import java.io.IOException;
import java.sql.Connection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ma.est.studentplanner.util.DBConnection;

@WebServlet("/test-connection")
public class TestConnectionServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain; charset=UTF-8");

        try (Connection cn = DBConnection.getConnection()) {

            response.getWriter().println("Connexion réussie !");

        } catch (Exception e) {

            getServletContext().log("Erreur de connexion à la base de données", e);

            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().println("Échec de connexion à la base de données.");
        }
    }
}