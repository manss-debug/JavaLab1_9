
package dao;

import domain.Person;
import exception.DAOException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

public class PersonDbDAO implements RepositoryDAO<Person> {

    private static final String SELECT_ALL =
            "SELECT id, roleid, firstname, lastname, phone, email " +
                    "FROM persons ORDER BY lastname ASC";

    private static final String SELECT_BY_ID =
            "SELECT id, roleid, firstname, lastname, phone, email " +
                    "FROM persons WHERE id = ?";

    private static final String INSERT =
            "INSERT INTO persons (roleid, firstname, lastname, phone, email) " +
                    "VALUES (?, ?, ?, ?, ?)";

    private static final String UPDATE =
            "UPDATE persons SET roleid = ?, firstname = ?, lastname = ?, " +
                    "phone = ?, email = ? WHERE id = ?";

    private static final String DELETE =
            "DELETE FROM persons WHERE id = ?";

    private final ConnectionBuilder builder = new DbConnectionBuilder();

    private Connection getConnection() throws SQLException {
        return builder.getConnection();
    }

    // Добавление сотрудника
    @Override
    public Long insert(Person person) throws DAOException {
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(
                     INSERT, new String[]{"id"})) {

            pst.setLong(1, person.getIdRole());
            pst.setString(2, person.getFirstName());
            pst.setString(3, person.getLastName());
            pst.setString(4, person.getPhone());
            pst.setString(5, person.getEmail());

            pst.executeUpdate();

            try (ResultSet rs = pst.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getLong("id");
                }
            }

            return -1L;

        } catch (Exception e) {
            throw new DAOException(e);
        }
    }

    // Изменение сотрудника
    @Override
    public void update(Person person) throws DAOException {
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(UPDATE)) {

            pst.setLong(1, person.getIdRole());
            pst.setString(2, person.getFirstName());
            pst.setString(3, person.getLastName());
            pst.setString(4, person.getPhone());
            pst.setString(5, person.getEmail());
            pst.setLong(6, person.getId());

            pst.executeUpdate();

        } catch (Exception e) {
            throw new DAOException(e);
        }
    }

    // Удаление сотрудника
    @Override
    public void delete(Long id) throws DAOException {
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(DELETE)) {

            pst.setLong(1, id);
            pst.executeUpdate();

        } catch (Exception e) {
            throw new DAOException(e);
        }
    }

    // Поиск сотрудника по ID
    @Override
    public Person findById(Long id) throws DAOException {
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(SELECT_BY_ID)) {

            pst.setLong(1, id);

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return fillPerson(rs);
                }
            }

        } catch (Exception e) {
            throw new DAOException(e);
        }

        return null;
    }

    // Получение всех сотрудников
    @Override
    public List<Person> findAll() throws DAOException {
        List<Person> list = new LinkedList<>();

        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(SELECT_ALL);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                list.add(fillPerson(rs));
            }

        } catch (Exception e) {
            throw new DAOException(e);
        }

        return list;
    }

    // Создание объекта Person из строки результата SQL
    private Person fillPerson(ResultSet rs) throws SQLException {
        Person person = new Person();

        person.setId(rs.getLong("id"));
        person.setFirstName(rs.getString("firstname"));
        person.setLastName(rs.getString("lastname"));
        person.setPhone(rs.getString("phone"));
        person.setEmail(rs.getString("email"));
        person.setIdRole(rs.getLong("roleid"));

        return person;
    }
}
