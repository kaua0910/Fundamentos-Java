package exercicios.exercicio3;

public class Menu {
    public static void main(String[] args) {

        Clock brlClock = new BRLClock();

        brlClock.setSecond(0);
        brlClock.setMinute(0);
        brlClock.setHour(25);

        System.out.println(brlClock.getTIme());

        System.out.println(new USClock().convert(brlClock).getTIme());


    }



}
