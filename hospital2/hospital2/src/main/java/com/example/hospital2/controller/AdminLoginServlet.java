package com.example.hospital2.controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


import java.io.IOException;

@WebServlet("/adminLogin")
public class AdminLoginServlet extends HttpServlet {

    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws IOException {

        String username =
                request.getParameter("username");

        String password =
                request.getParameter("password");

        if(
                username.equals("dhinesh") &&
                        password.equals("1234")
        ){

            response.sendRedirect("details.html");

        }else{

            response.getWriter().println(
                    "Wrong Username or Password"
            );

        }

    }

}