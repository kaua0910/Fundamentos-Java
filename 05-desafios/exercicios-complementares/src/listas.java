import java.util.ArrayList;

public class listas {
    public static void addListas(ArrayList<String> listas, String tarefas ) {
        listas.add(tarefas);
    }

    public static void MostrarLinhas(ArrayList<String>lista){
        for (int i = 0; i < lista.size(); i++) {
            System.out.println("Tarefa " + (i +1) + ": " + lista.get(i));
        }
    }



    public static void main(String[] args) {
        ArrayList<String> lista = new ArrayList<String>();

        addListas(lista, "estudar Java");
        addListas(lista, "estudar Python");
        addListas(lista, "estudar Cyber");

        MostrarLinhas(lista);

    }
}
