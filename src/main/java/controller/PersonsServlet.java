
package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/PersonsServlet")
public class PersonsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter writer = response.getWriter();

        try {
            writer.println("<!DOCTYPE html>");
            writer.println("<html lang='ru'>");
            writer.println("<head>");
            writer.println("<meta charset='UTF-8'>");
            writer.println("<title>Сервлет сотрудников</title>");
            writer.println("</head>");
            writer.println("<body>");
            writer.println("<h2>Привет PersonsServlet!</h2>");
            writer.println("<p>Сервлет сотрудников успешно работает.</p>");
            writer.println("<a href='/persons/'>На главную</a>");
            writer.println("</body>");
            writer.println("</html>");
        } finally {
            writer.close();
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
