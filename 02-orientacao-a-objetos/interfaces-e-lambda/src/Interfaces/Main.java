package Interfaces;

public class Main {
    public static void main(String[] args) {

        MusicPlayer musicPlayer = new Computer();
        VideoPlayer videoPlayer = new Computer();


        runMusic(musicPlayer);
        runVideo(videoPlayer);
    }

    public static void runVideo(VideoPlayer videoPlayer) {
        videoPlayer.playVideo();
    }
    public static void runMusic(MusicPlayer musicPlayer) {
        musicPlayer.playMusic();
    }

}
























//Interfaces.MusicPlayer music = new Interfaces.MusicPlayer() {
//            @Override
//            public void playMusic() {
//                System.out.println("tocando a musica");
//            }
//
//            @Override
//            public void stopMusic() {
//
//            }
//
//            @Override
//            public void pauseMusic() {
//
//            }
//        };
//        music.playMusic();