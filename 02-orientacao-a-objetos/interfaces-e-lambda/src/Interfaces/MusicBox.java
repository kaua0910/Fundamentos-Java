package Interfaces;

public  class MusicBox implements MusicPlayer {


    @Override
    public void playMusic() {
        System.out.println("o a caixa de musica esta tocando music");
    }

    @Override
    public void stopMusic() {
        System.out.println("o a caixa de musica parou a musica");
    }

    @Override
    public void pauseMusic() {
        System.out.println("o a caixa de musica esta pausando video");
    }
}
