import br.com.dio.dao.userDao;
import br.com.dio.exepition.CustomException;
import br.com.dio.exepition.EmptyStorageExeption;
import br.com.dio.exepition.UserNotFoundException;
import br.com.dio.model.MenuOptions;
import br.com.dio.model.UserModel;
import br.com.dio.validator.UserValidador.ValidatorException;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import static br.com.dio.validator.UserValidador.UserValidator.veryModel;
import static java.time.LocalDate.parse;

public class Main {

    private final static userDao dao = new userDao();
    private final static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {



        while(true){

            System.out.println("Bem vindo ao cadastro de usuarios, " +
                "selecione a operaçao desejada: ");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - atualizar");
            System.out.println("3 - Excluir");
            System.out.println("4 - Buscar por identificador");
            System.out.println("5 - Listar");
            System.out.println("6 - Sair");

            var userInput = input.nextInt();
            input.nextLine();
            if (userInput <1 || userInput > MenuOptions.values().length){
                System.out.println("opcao invalida");
                continue;
            }

            var selectedOption = MenuOptions.values()[userInput -1];
                switch (selectedOption){
                    case Save -> {
                       try {
                        dao.save(requestUserSave());
                        System.out.println("Salvo com sucesso!");
                       }catch (CustomException | ValidatorException ex){
                           System.out.println(ex.getMessage());
                           ex.printStackTrace();
                       }
                    }



                case Update ->  {
                try {


                        dao.update(requestUserUpdate());
                        System.out.println("Atualizado com sucesso!");


                }catch (EmptyStorageExeption | UserNotFoundException ex){
                    System.out.println(ex.getMessage());
                }catch (ValidatorException ex) {
                    System.out.println(ex.getMessage());
                    ex.printStackTrace();
                }
                finally {
                    System.out.println("===============");
                }
                }
                case Delete ->{
                    try {


                        dao.delete(requstId());
                    System.out.println("Usuario excluido com sucesso!");
                }catch (EmptyStorageExeption | UserNotFoundException ex){
                        System.out.println(ex.getMessage());
                    }finally {
                        System.out.println("===============");
                    }
                }
                    case FindBy -> {
                        try {
                            var id = requstId();
                            var users = dao.findById(id);
                            System.out.printf("usuarios com o id %s: ", id);
                            System.out.println(users);
                    }catch (EmptyStorageExeption | UserNotFoundException ex){
                            System.out.println(ex.getMessage());
                        }finally {
                            System.out.println("===============");
                        }
                    }

                    case IdFindAll -> {
                        var users = dao.findAll();
                        System.out.println("usuarios cadastrados");
                        System.out.println("--------------");
                        users.forEach(System.out::println);
                        System.out.println("--------FIM------");
                    }

                    case EXIT ->
                        System.exit(0);



            }
        }
    }
private static long requstId(){

    System.out.print("Informe o Id do Usuario: ");
    return input.nextLong();
}


private static UserModel requestUserSave() throws ValidatorException {

        System.out.print("Informe o Nome do Usuario: ");
        var name = input.nextLine();

        System.out.print("Informe o email do Usuario: ");
        var email = input.nextLine();
        System.out.print("informe sua data de nacimento dd/MM/yyyy: ");
        var birthayString = input.next();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        var birthday = parse(birthayString, formatter);




            return validateInputs(0,name, email, birthday);



    }

    private static UserModel validateInputs(final long id,
                                     final String name, final String email, final LocalDate
                                       birthday)  {

        var user = new UserModel(id,name,email,birthday);
        try {
            veryModel(user);
            return user;
        }catch (ValidatorException ex){
            throw new CustomException("o seu modelo contem erros" + ex.getMessage(), ex);
        }

    }

    private static UserModel requestUserUpdate() throws ValidatorException {

        System.out.print("Informe o Id do Usuario: ");
        var id = input.nextLong();
        System.out.print("Informe o Nome do Usuario: ");
        var name = input.next();
        System.out.print("Informe o email do Usuario: ");
        var email = input.next();
        System.out.print("Informe a data de nacimento do Usuario: dd/MM/yyyy");
        var birthayString = input.next();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        var birthday = parse(birthayString, formatter);


        return validateInputs(id,name,email,birthday);
    }

}
