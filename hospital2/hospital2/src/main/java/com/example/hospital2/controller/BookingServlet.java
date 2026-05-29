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

@WebServlet("/bookAppointment")
public class BookingServlet extends HttpServlet {

    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws SecurityException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        try{

            String patientName =
                    request.getParameter("patientName");

            String patientEmail =
                    request.getParameter("patientEmail");

            int patientAge =
                    Integer.parseInt(
                            request.getParameter("patientAge")
                    );

            String guardianName =
                    request.getParameter("guardianName");

            String relationship =
                    request.getParameter("relationship");

            String guardianPhone =
                    request.getParameter("guardianPhone");

            String doctorName =
                    request.getParameter("doctorName");

            String appointmentDate =
                    request.getParameter("appointmentDate");

            String patientReason =
                    request.getParameter("patientReason");

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "INSERT INTO patients(patient_name,patient_email,patient_age,guardian_name,relationship_name,guardian_phone,doctor_name,appointment_date,patient_reason) VALUES(?,?,?,?,?,?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, patientName);
            ps.setString(2, patientEmail);
            ps.setInt(3, patientAge);
            ps.setString(4, guardianName);
            ps.setString(5, relationship);
            ps.setString(6, guardianPhone);
            ps.setString(7, doctorName);
            ps.setString(8, appointmentDate);
            ps.setString(9, patientReason);

            int rows = ps.executeUpdate();

            if(rows > 0){

                out.println("Appointment Booked Successfully");

            }else{

                out.println("Booking Failed");

            }

        }catch(Exception e){

            e.printStackTrace();

        }

    }

}