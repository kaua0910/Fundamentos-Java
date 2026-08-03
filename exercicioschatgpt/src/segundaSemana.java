import java.util.ArrayList;
import java.util.Scanner;

public class segundaSemana {
    public static void  tarefas(ArrayList<String> lista, String tarefa){
        lista.add(tarefa);
        }

    public static void mostrarTarefas(ArrayList<String> lista){
        for(int i = 0;i < lista.size();i++){
            System.out.println("tarefas" + (i+1) + ":" + lista.get(i));
    }
    }
    public static void removerTarefa(ArrayList<String> lista, int numero){


        if (numero >= 1 && numero <= lista.size()){
            lista.remove(numero - 1);
        }
        else {
            System.out.println("erro ao remover o numero invalido\n");
        }
    }

    public static void main (String [] args) {
            ArrayList<String> lista = new ArrayList<>();
            Scanner input = new Scanner(System.in);

            tarefas(lista, "Estudar Java");
            tarefas(lista, "Estudar Python");
            tarefas(lista, "Estudar Logica de Programaçao");
            mostrarTarefas(lista);

            System.out.println("adicione uma nova tarefa: ");
            String novaTarefa = input.nextLine();

            tarefas(lista, novaTarefa);
            mostrarTarefas(lista);

            System.out.println("escolha qual tarefa vai remover: ");
        int numero = input.nextInt();
        removerTarefa(lista, numero);
            System.out.println("lista atualizada: ");
            mostrarTarefas(lista);
            input.close();

        }


}