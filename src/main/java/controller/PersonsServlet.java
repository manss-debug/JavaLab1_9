
package controller;

import dao.ConnectionProperty;
import dao.PersonDbDAO;
import dao.RoleDbDAO;
import domain.Person;
import domain.Role;
import exception.DAOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/person")
public class PersonsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private PersonDbDAO personDAO;
    private RoleDbDAO roleDAO;

    @Override
    public void init() throws ServletException {
        personDAO = new PersonDbDAO();
        roleDAO = new RoleDbDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        try {
            List<Person> persons = personDAO.findAll();
            List<Role> roles = roleDAO.findAll();

            // Для каждого сотрудника определяем его должность
            for (Person person : persons) {
                person.setRole(
                        roleDAO.FindById(person.getIdRole(), roles)
                );
            }

            request.setAttribute("persons", persons);
            request.setAttribute("roles", roles);

            request.getRequestDispatcher("/views/person.jsp")
                    .forward(request, response);

        } catch (DAOException e) {
            throw new ServletException("Не удалось загрузить сотрудников", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
}
