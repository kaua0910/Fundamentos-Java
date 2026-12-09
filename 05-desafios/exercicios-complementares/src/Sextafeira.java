import java.util.ArrayList;
import java.util.Scanner;

public class Sextafeira {
    public static void adicionarTarefas(ArrayList<String> tarefa, String estudo){
        tarefa.add(estudo);

    }
    public static void mostrarTarefa(ArrayList <String> estudo){
        for(int i = 0; i< estudo.size(); i++){
            System.out.println("Estudo " + (i + 1) + ": " + estudo.get(i));
        }
    }
public static void removerTarefa(ArrayList <String> estudo, int numero){
        if (numero >= 1 && numero <= estudo.size()){
            estudo.remove(numero - 1);
        }
       else {
           System.out.println("numero invalido \n");
        }
}

public static void mostrartotaldeTarefa(ArrayList <String> estudo){
        System.out.println("Total de tarefa: " + estudo.size());
}








    public static void main(String[] args) {
        ArrayList <String> tarefa = new ArrayList<>();
        Scanner input = new Scanner(System.in);

        adicionarTarefas(tarefa, "Java");
        adicionarTarefas(tarefa, "Cyber");
        adicionarTarefas(tarefa, "Revisao");
        mostrarTarefa(tarefa);

        mostrartotaldeTarefa(tarefa);

        System.out.println("adicione uma tarefa: ");
        String novatarefa = input.nextLine();
        adicionarTarefas(tarefa, novatarefa);
        mostrarTarefa(tarefa);
        mostrartotaldeTarefa(tarefa);

        System.out.println("agora remova uma tarefa: ");
        int numero =  input.nextInt();
        removerTarefa(tarefa, numero);

        mostrarTarefa(tarefa);
       mostrartotaldeTarefa(tarefa);

        input.close();



    }
}
