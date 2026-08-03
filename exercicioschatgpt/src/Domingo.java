import java.util.ArrayList;
import java.util.Scanner;


public class Domingo {
    public static void ListasDeMusicas(ArrayList<String>list, String musicas){
        list.add(musicas);
    }

    public static void mostrarMusicas(ArrayList<String>lista){
        for(int i=0;i < lista.size();i++){
            System.out.println("musicas" + (i+1) + ":" + lista.get(i));
        }
    }
    public static void recomendarMusicas(String tiposdemusicas){
        if(tiposdemusicas.equalsIgnoreCase("calma")){
            System.out.println("ent eu indico vc escutar Pensa em Mim, do cantos 2Diniz: ");
        }
        else if(tiposdemusicas.equalsIgnoreCase("rap")){
            System.out.println("ent eu indico vc escutar Imprevisto, do Yagopro : ");
        }
        else if(tiposdemusicas.equalsIgnoreCase("trap")){
            System.out.println("ent eu indico vc escutar Gorila, do Matue : ");
        }
        else if(tiposdemusicas.equalsIgnoreCase("funk-americano")){
            System.out.println("ent eu indico vc escutar 21Questions, do fifyty-cent : ");
        }
        else if(tiposdemusicas.equalsIgnoreCase("pagode")){
            System.out.println("ent eu indico vc escutar Dengo, do Joao Gomes: ");
        }
        else if(tiposdemusicas.equalsIgnoreCase("rap-anime")){
            System.out.println("ent eu indico vc escutar : ");
        }
        else {
            System.out.println("escolha uma opçao da lista");
        }
    }


    public static void main(String[] args) {
        ArrayList<String> lista = new ArrayList<String>();
        Scanner input = new Scanner(System.in);


        ListasDeMusicas(lista, "calma");
        ListasDeMusicas(lista, "rap");
        ListasDeMusicas(lista, "trap");
        ListasDeMusicas(lista, "funk-americano");
        ListasDeMusicas(lista, "pagode");
        ListasDeMusicas(lista, "rap-anime");
        mostrarMusicas(lista);

        System.out.println("qual tipo de musica vc quer: ");

        String tiposdemusicas = input.nextLine();
        recomendarMusicas(tiposdemusicas);

        input.close();
    }
}
