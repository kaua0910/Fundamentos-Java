package br.com.dio.model;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.Objects;


public class UserModel {

    private long id;

    private String nome;

    private String email;

    private LocalDate birthday;

    public UserModel(long id, String nome,
    String email, LocalDate birthday)
    {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.birthday = birthday;
    }

    public UserModel() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        UserModel userModel = (UserModel) o;
        return id == userModel.id && Objects.equals(nome, userModel.nome)
                && Objects.equals(email, userModel.email)
                && Objects.equals(birthday, userModel.birthday);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nome, email, birthday);
    }

    @Override
    public String toString() {
        return "UserModel{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", email='" + email + '\'' +
                ", birthday=" + birthday +
                '}';
    }

}

