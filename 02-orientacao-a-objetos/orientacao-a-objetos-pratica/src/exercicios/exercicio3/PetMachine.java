package exercicios.exercicio3;

public class PetMachine {

    private boolean clean = true;

    private int shampoo = 10;


    private int water = 30;

    private Pet pet = null;



    public void takeShowerInAPet(){

        if (this.pet == null){
            System.out.println("coloque o pet na maquina para iniciar o banho");
            return;
        }

        if (water < 10 || shampoo < 2){
            System.out.println("agua ou shampo insuficiente");
        return;
        }



        this.water -= 10;
        this.shampoo -= 2;


       pet.setClean(true);
        System.out.println("o pet " + pet.getName() + " esta tomando banho");



    }

    public void addWater(){
        if (this.water == 30){
            System.out.println("a capacitade de agua esta no maximo");
            return;
        }
        water= Math.min(30, water + 2);
        System.out.println("agora possuimos: "+ water+ "de agua");
    }




    public void addShampoo(){
        if (this.shampoo == 10){
            System.out.println("a capacidade de shampoo esta no maximo");
            return;
        }
        shampoo =  Math.min(10, shampoo + 2);
        System.out.println("agora possuimos: "+ shampoo+ "de shampoo");
    }

    public int getShampoo() {
        return shampoo;
    }

    public int getWater() {
        return water;
    }

    public boolean hasPet() {

        return pet != null;

    }

    public void setPet(Pet pet) {


        if (pet == null) {
            System.out.println("nenhum pet foi informado");
            return;
        }

        if (!this.clean){

            System.out.println("a maquina esta suja, precisa ser limpa antes de outro pet");
            return;
        }


        if (hasPet()){
            System.out.println("o pet " + this.pet.getName() + " esta tomando banho");
            return;
        }

        this.pet = pet;
        System.out.println("O pet " + pet.getName() + " foi colocado na maquina!!");
    }

    public void removePet(){
        if  (this.pet == null){
            System.out.println("não há pet na maquina ");
            return;
        }

        if (!this.pet.isClean()){
            System.out.println("a maquina esta suja");
            this.clean = false;
        }


        System.out.println("o pet " + this.pet.getName() + " foi tirado da maquina");
        this.pet = null;
    }

    public void washMachine(){

       if (this.clean){
           System.out.println("a maquina ja esta limpa");
           return;
       }
       else if(water >= 3 && shampoo >= 1 ){this.clean = true;
            System.out.println("a maquina esta limpa");
            this.water -= 3;
            this.shampoo -= 1;
       return;}
        else{
            System.out.println("a maquina n possiu os recursos necessarios");
            return;
        }
    }







}
