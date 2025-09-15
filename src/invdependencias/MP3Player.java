package invdependencias;

//Implementacion concreta apra archivos mp3
public class MP3Player implements MusicPlayer {
    @Override
    public void play(String filename) {
        System.out.println("Reproduciendo MP3: " + filename);
    }
}
