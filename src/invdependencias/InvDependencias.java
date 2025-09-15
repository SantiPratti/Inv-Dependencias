package invdependencias;


public class InvDependencias {
    public static void main(String[] args) {
        MusicPlayer mp3 = new MP3Player();
        MusicApp app1 = new MusicApp(mp3);
        app1.playSong("cancion.mp3");

        MusicPlayer flac = new FLACPlayer();
        MusicApp app2 = new MusicApp(flac);
        app2.playSong("cancion.flac");
    }
}

// Si mañana agregamos un StreamingPlayer, no hay que tocar MusicApp
// Solo implementamos la interfaz MusicPlayer y listo