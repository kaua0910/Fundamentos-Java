package keywords.Default;



public class Client {

    private String name;

    private int age;


    private Adress address = new Adress();

    public String getName() {
        System.out.println(address.description);
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
