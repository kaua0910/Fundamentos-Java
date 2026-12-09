package domanin;

public non-sealed class Maneger extends Employee{

    private String Login;

    private String Password;

    private double commision;

    public Maneger(String code,
                   String name,
                   String address,
                   int age,
                   double salary,
                   String login,
                   String password,
                   double commision) {
        super(code, name, address, age, salary);
        this.Login = login;
        this.Password = password;
        this.commision = commision;

    }
    public String getCode(){

        return "MN" + super.getCode();
    }

    public Maneger() {

    }
    @Override
    public double getFullSalary() {
        return this.salary + this.commision;
    }

    public String getLogin() {
        return Login;
    }

    public void setLogin(String login) {
        Login = login;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String password) {
        Password = password;
    }

    public double getCommision() {
        return commision;
    }

    public void setCommision(double commision) {
        this.commision = commision;
    }

    public double getFullSalary(double extra) {
        return this.getFullSalary() + extra;
    }
}
