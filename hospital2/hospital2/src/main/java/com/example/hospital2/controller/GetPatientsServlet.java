package com.example.hospital2.controller;



import com.example.hospital2.Db.DBConnection;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/getPatients")
public class GetPatientsServlet extends HttpServlet {

    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws IOException {

        response.setContentType("text/html");

        PrintWriter out =
                response.getWriter();

        try{

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM patients";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            out.println("<html>");
            out.println("<head>");

            out.println("<title>Patients</title>");

            out.println("<style>");

            out.println("body{font-family:Poppins;padding:30px;background:#eef2ff;}");

            out.println(".card{background:white;padding:20px;margin-bottom:20px;border-radius:15px;box-shadow:0 5px 15px rgba(0,0,0,0.1);}");

            out.println("h2{color:#2563eb;}");

            out.println("</style>");

            out.println("</head>");
            out.println("<body>");

            out.println("<h1>Hospital Admin Dashboard</h1>");

            while(rs.next()){

                out.println("<div class='card'>");

                out.println("<h2>");

                out.println(
                        rs.getString("patient_name")
                );

                out.println("</h2>");

                out.println("<p>");

                out.println(
                        "<b>Email :</b> " +
                                rs.getString("patient_email")
                );

                out.println("</p>");

                out.println("<p>");

                out.println(
                        "<b>Age :</b> " +
                                rs.getInt("patient_age")
                );

                out.println("</p>");

                out.println("<p>");

                out.println(
                        "<b>Doctor :</b> " +
                                rs.getString("doctor_name")
                );

                out.println("</p>");

                out.println("<p>");

                out.println(
                        "<b>Date :</b> " +
                                rs.getString("appointment_date")
                );

                out.println("</p>");

                out.println("<p>");

                out.println(
                        "<b>Guardian :</b> " +
                                rs.getString("guardian_name")
                );

                out.println("</p>");

                out.println("<p>");

                out.println(
                        "<b>Phone :</b> " +
                                rs.getString("guardian_phone")
                );

                out.println("</p>");

                out.println("<p>");

                out.println(
                        "<b>Reason :</b> " +
                                rs.getString("patient_reason")
                );

                out.println("</p>");

                out.println("</div>");

            }

            out.println("</body>");
            out.println("</html>");

        }catch(Exception e){

            e.printStackTrace();

        }

    }

}