
package dao;

import domain.Role;
import exception.DAOException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

public class RoleDbDAO implements RepositoryDAO<Role> {

    private static final String SELECT_ALL =
            "SELECT id, rolename FROM roles ORDER BY rolename ASC";

    private static final String SELECT_BY_ID =
            "SELECT id, rolename FROM roles WHERE id = ?";

    private static final String INSERT =
            "INSERT INTO roles (rolename) VALUES (?)";

    private static final String UPDATE =
            "UPDATE roles SET rolename = ? WHERE id = ?";

    private static final String DELETE =
            "DELETE FROM roles WHERE id = ?";

    private final ConnectionBuilder builder = new DbConnectionBuilder();

    private Connection getConnection() throws SQLException {
        return builder.getConnection();
    }

    // Добавление должности
    @Override
    public Long insert(Role role) throws DAOException {

        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(
                     INSERT, new String[]{"id"})) {

            pst.setString(1, role.getNamerole());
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

    // Изменение должности
    @Override
    public void update(Role role) throws DAOException {

        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(UPDATE)) {

            pst.setString(1, role.getNamerole());
            pst.setLong(2, role.getId());
            pst.executeUpdate();

        } catch (Exception e) {
            throw new DAOException(e);
        }
    }

    // Удаление должности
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

    // Поиск должности по ID
    @Override
    public Role findById(Long id) throws DAOException {

        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(SELECT_BY_ID)) {

            pst.setLong(1, id);

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return fillRole(rs);
                }
            }

        } catch (Exception e) {
            throw new DAOException(e);
        }

        return null;
    }

    // Получение всех должностей
    @Override
    public List<Role> findAll() throws DAOException {

        List<Role> list = new LinkedList<>();

        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(SELECT_ALL);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                list.add(fillRole(rs));
            }

        } catch (Exception e) {
            throw new DAOException(e);
        }

        return list;
    }

    // Создание объекта Role из результата SQL-запроса
    private Role fillRole(ResultSet rs) throws SQLException {

        Role role = new Role();
        role.setId(rs.getLong("id"));
        role.setNamerole(rs.getString("rolename"));

        return role;
    }

    // Поиск должности по ID в готовом списке
    public Role FindById(Long id, List<Role> roles) {

        if (roles != null) {
            for (Role role : roles) {
                if (role.getId().equals(id)) {
                    return role;
                }
            }
        }

        return null;
    }
}
