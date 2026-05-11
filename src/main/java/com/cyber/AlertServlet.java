package com.cyber;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet("/alert")

public class AlertServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        int alertId =
                Integer.parseInt(request.getParameter("alertId"));

        String alertType =
                request.getParameter("alertType");

        String message =
                request.getParameter("message");

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "INSERT INTO alerts VALUES (?, ?, ?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, alertId);
            ps.setString(2, alertType);
            ps.setString(3, message);

            ps.executeUpdate();

            response.sendRedirect("success.jsp");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}