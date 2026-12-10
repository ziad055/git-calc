package com.example.firstjakartaapp;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "calculate",value="/calculate")
public class Calculateservlet extends HttpServlet{
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

        double a=Double.parseDouble(request.getParameter("num1"));
        double b=Double.parseDouble(request.getParameter("num2"));
        String c=request.getParameter("operations");

        switch (c){
            case "+":
                response.getWriter().println("<h1>Result: " + (a+b) + "</h1>");
                break;
            case "/":
                response.getWriter().println("<h1>Result: " + (a/b) + "</h1>");
                break;
            case"*":
                response.getWriter().println("<h1>Result: " + (a*b) + "</h1>");
                break;
            case"-":
                response.getWriter().println("<h1>Result: " + (a-b) + "</h1>");
                break;
            default:
                response.getWriter().println("<h1>Result: "  + "error" + "</h1>");
                break;
        }
    }
}