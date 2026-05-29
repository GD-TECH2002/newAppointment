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

@WebServlet("/searchPatient")
public class PatientSearchServlet extends HttpServlet {

    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws IOException {

        response.setContentType("text/html");

        PrintWriter out =
                response.getWriter();

        try{

            String patientName =
                    request.getParameter("patientName");

            String patientEmail =
                    request.getParameter("patientEmail");

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM patients WHERE patient_name=? AND patient_email=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, patientName);
            ps.setString(2, patientEmail);

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()){

                out.println("<h2>Patient Details</h2>");

                out.println(
                        "Name : " +
                                rs.getString("patient_name")
                );

                out.println("<br>");

                out.println(
                        "Doctor : " +
                                rs.getString("doctor_name")
                );

                out.println("<br>");

                out.println(
                        "Date : " +
                                rs.getString("appointment_date")
                );

            }else{

                out.println("Patient Not Found");

            }

        }catch(Exception e){

            e.printStackTrace();

        }

    }

}