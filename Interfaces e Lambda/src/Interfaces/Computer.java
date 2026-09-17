package Interfaces;

public  class Computer implements VideoPlayer, MusicPlayer {


    @Override
    public void playMusic() {
        System.out.println("o computer esta tocando music");
    }

    @Override
    public void stopMusic() {
        System.out.println("o computer parou a musica");
    }

    @Override
    public void pauseMusic() {
        System.out.println("o computer esta pausandomusica");
    }

    @Override
    public void playVideo() {
        System.out.println("o computer esta tocando video");
    }

    @Override
    public void stopVideo() {
        System.out.println("o computer esta parado video");
    }

    @Override
    public void pauseVideo() {
        System.out.println("o computer esta pausando video");
    }
}
