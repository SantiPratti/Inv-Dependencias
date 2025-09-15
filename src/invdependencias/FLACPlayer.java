package invdependencias;

//Implementacion concreta apra archivos FLAC
public class FLACPlayer implements MusicPlayer {
    @Override
    public void play(String filename) {
        System.out.println("Reproduciendo FLAC: " + filename);
    }
}