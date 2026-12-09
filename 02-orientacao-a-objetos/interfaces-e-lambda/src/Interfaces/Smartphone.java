package Interfaces;

public  class Smartphone implements VideoPlayer, MusicPlayer {


    @Override
    public void playMusic() {
        System.out.println("o smartphone esta tocando music");
    }

    @Override
    public void stopMusic() {
        System.out.println("o smartphone parou a musica");
    }

    @Override
    public void pauseMusic() {
        System.out.println("o smartphone esta pausando video");
    }

    @Override
    public void playVideo() {
        System.out.println("o smartphone esta pausando video");
    }

    @Override
    public void stopVideo() {
        System.out.println("o smartphone esta pausando video");
    }

    @Override
    public void pauseVideo() {
        System.out.println("o smartphone esta pausando video");
    }
}
