
package controller;

import dao.ConnectionProperty;
import dao.RoleDbDAO;
import domain.Role;
import exception.DAOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/role")
public class RoleServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private RoleDbDAO dao;

    @Override
    public void init() throws ServletException {
        dao = new RoleDbDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        try {
            List<Role> roles = dao.findAll();
            request.setAttribute("roles", roles);

            request.getRequestDispatcher("/views/role.jsp")
                    .forward(request, response);

        } catch (DAOException e) {
            throw new ServletException("Не удалось загрузить должности", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
}
