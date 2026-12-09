
package domain;

/**
 * Класс для данных сотрудника
 */
public class Person {

    // Идентификатор сотрудника
    private Long id;

    // Имя
    private String firstName;

    // Фамилия
    private String lastName;

    // Телефон
    private String phone;

    // Электронная почта
    private String email;

    // Внешний ключ — ссылка на сущность Role
    private Long idRole;

    // Навигационное свойство — ссылка на должность
    private Role role;

    // Конструктор без параметров
    public Person() {
    }

    // Конструктор с данными сотрудника и должностью
    public Person(String firstName, String lastName, String phone,
                  String email, Role role) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.role = role;

        if (role != null) {
            this.idRole = role.getId();
        }
    }

    // Конструктор с внешним ключом
    public Person(String firstName, String lastName, String phone,
                  String email, Long idRole, Role role) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.role = role;
        this.idRole = idRole;
    }

    // Полный конструктор
    public Person(Long id, String firstName, String lastName,
                  String phone, String email, Long idRole, Role role) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.idRole = idRole;
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getIdRole() {
        return idRole;
    }

    public void setIdRole(Long idRole) {
        this.idRole = idRole;
    }

    public Role getRoleObject() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
        this.idRole = role == null ? null : role.getId();
    }

    // Возвращает название должности
    public String getRole() {
        return role == null ? null : role.getNamerole();
    }

    @Override
    public String toString() {
        return "Person {" +
                "Id = " + id +
                ", firstName = " + firstName +
                ", lastName = " + lastName +
                ", phone = " + phone +
                ", email = " + email +
                ", namerole = " + getRole() +
                "}";
    }
}
