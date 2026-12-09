import java.util.ArrayList;
import java.util.Scanner;

public class QuartaFeira {
    public static void adicionarTarefas(ArrayList<String> tarefa, String materias){
//        deixa mais facil adicionar itens na tabela, pois deixa td em um comando so
        tarefa.add(materias);
    }
public static void mostrarEstudos(ArrayList<String> estudo){
//         "i" = 0; "i" é menor q o tamnho da tabela (estiso.size();); "i++" adiciona um item por vez na tabela
        for(int i = 0; i< estudo.size(); i++){
            System.out.println("Estudo " + (i + 1) + ": " + estudo.get(i));
        }
}

public static void removerTarefa(ArrayList<String> tarefa, int numero){
//        significado da linha de baixo: Se o número digitado for maior ou igual a 1
//    E for menor ou igual ao tamanho da lista,
//            então remova a tarefa correspondente.

    if(numero >= 1 && numero <= tarefa.size()){
            tarefa.remove(numero - 1);
        }
        else{
            System.out.println("erro ao remover o numero invalido\n");
        }
}




public static void main(String[] args) {

        ArrayList<String> tarefa = new ArrayList<>();
        Scanner input = new Scanner(System.in);

        adicionarTarefas(tarefa, "focar em Java");
        adicionarTarefas(tarefa, "depois Cyber");
        adicionarTarefas(tarefa, "e por ultimo fazer curso de IA");
        mostrarEstudos(tarefa);

        System.out.println("digite mais um estudo: ");
        String novoEstudo = input.nextLine();
        adicionarTarefas(tarefa, novoEstudo);

        mostrarEstudos(tarefa);

    System.out.println("Digite o numero do estudo que deseja remover: ");
    int numero = input.nextInt();
        removerTarefa(tarefa, numero);
        mostrarEstudos(tarefa);

        input.close();
    }
}
