package keywords.Final;

public final class Client {

    private  String name;

    private static String staticname;

    public static String getStaticname() {
        return staticname;
    }

    public static void setStaticname(String param) {
        staticname = param;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

