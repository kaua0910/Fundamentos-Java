package keywords.Private;

public class main {
    public static void main(String[] args) {
        var client = new Client();
        client.setName("Kaua");
        client.setStaticname("staticName");
        System.out.println(client.getName());
        System.out.println(client.getStaticname());
        System.out.println("==============");

        var client2 = new Client();
        System.out.println(client2.getName());
        System.out.println(client2.getStaticname());
    }

}

//allt + shift para remover imports n usados
