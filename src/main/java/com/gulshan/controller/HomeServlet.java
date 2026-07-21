package com.gulshan.controller;

import java.io.IOException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        response.setContentType("text/html");

        if("admin".equals(username) &&
                "admin123".equals(password)) {

            response.getWriter().println(
                    "<h1>Login Successful</h1>" +
                            "<h2>Welcome " + username + "</h2>"
            );

        } else {

            response.getWriter().println(
                    "<h1>Invalid Username or Password</h1>"
            );
        }
    }
}