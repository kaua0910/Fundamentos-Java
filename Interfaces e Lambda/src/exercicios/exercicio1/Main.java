package exercicios.exercicio1;




public class Main {
    public static void main(String[] args) {

        ServiçodeMensagem serviçodeMensagemEmail = new E_mail();
        ServiçodeMensagem serviçodeMensagemSms = new SMS();
        ServiçodeMensagem serviçodeMensagemRedesSocias = new Redes_Sociais();
        ServiçodeMensagem serviçodeMensagemWhatsApp = new WhatsApp();

        runMensagens(serviçodeMensagemEmail);
        runMensagens(serviçodeMensagemRedesSocias);
        runMensagens(serviçodeMensagemSms);
        runMensagens(serviçodeMensagemWhatsApp);

    }

    public static void runMensagens(ServiçodeMensagem Mensagem) {

        Mensagem.enviarmensagem("");
    }
    }


//MusicPlayer musicPlayer = new Computer();
//VideoPlayer videoPlayer = new Computer();
//
//
//runMusic(musicPlayer);
//runVideo(videoPlayer);
//    }
//
//public static void runVideo(VideoPlayer videoPlayer) {
//    videoPlayer.playVideo();
//}
//public static void runMusic(MusicPlayer musicPlayer) {
//    musicPlayer.playMusic();
//}
//
//}