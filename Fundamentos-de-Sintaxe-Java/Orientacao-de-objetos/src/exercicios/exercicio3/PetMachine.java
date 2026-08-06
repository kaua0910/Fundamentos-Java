package exercicios.exercicio3;

public class PetMachine {

    private boolean clean = true;

    private int shampo = 10;


    private int water = 30;

    private Pet pet = null;



    public void taakeShowerinAPet(){

        if (water < 10 || shampo < 2){
            System.out.println("agua ou shampo insuficiente");
        }

        if (this.pet == null){
            System.out.println("coloque o pet na maquina para iniciar o banho");
            return;
            }

        this.water -= 30;
        this.shampo -= 2;


       pet.setClean(true);
        System.out.println("o pet " + pet.getName() + " esta tomando banho");



    }

    public void addWater(){
        if (this.water == 30){
            System.out.println("a capacitade de agua esta no maximo");
            return;
        }
        water= Math.min(water, water + 2);
        System.out.println("agr possuimos: "+ water+ "de agua");
    }




    public void addShampoo(){
        if (this.shampo == 10){
            System.out.println("a capacitade de shamppo esta no maximo");
            return;
        }
        shampo =  Math.min(shampo, shampo + 2);
        System.out.println("agr possuimos: "+ shampo+ "de shampoo");
    }

    public int getShampo() {
        return shampo;
    }

    public int getWater() {
        return water;
    }

    public boolean hasPet() {

        return pet != null;

    }

    public void setPet(Pet pet) {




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
            System.out.println("n há pet na maquina ");
            return;
        }

        this.clean = false;


        System.out.println("o pet " + this.pet.getName() + " foi tirado da maquina");
        this.pet = null;
    }

    public void washMachine(){

        this.water -= 10;
        this.shampo -= 2;
        this.clean = true;
        System.out.println("a maquina esta limpa");
    }







}
