package InterfacesFuncionais;


import java.util.List;

import java.util.function.Function;

public class Main {
    public static void main(String[] args) {
        List<User> users = List.of(new User("maria", 21), new User("Joao", 32),
                new User("kaua", 16), new User("Ana", 22));

        printStringvalue(User::name, users);
        printStringvalue(user -> String.valueOf(user.age()), users);
        printStringvalue(Record::toString, users);


//        users.forEach((User user) -> {
//            System.out.println(user);
//
//        });


    }
    private static void printStringvalue(Function<User, String> callback, List<User> users) {

        users.forEach(u -> System.out.println(callback.apply(u)));







    }
}



//public static void main(String[] args) {
//    List<User> user = List.of(new User("maria", 21), new User("Joao", 32),
//            new User("kaua", 16), new User("Ana", 22));
//
//
//    user.forEach(new Consumer<User>()
//
//    {
//
//
//        @Override
//        public void accept ( final User user){
//            System.out.println(user);
//        }
//
//
//    });
//
//}

//public static void main(String[] args) {
//    List<User> user = List.of(new User("maria", 21), new User("Joao", 32),
//            new User("kaua", 16), new User("Ana", 22));
//    var consumer = new Consumer<User>() {
//
//
//        @Override
//        public void accept(User user) {
//            System.out.println(user);
//        }
//    };
//    user.forEach(consumer);
//}