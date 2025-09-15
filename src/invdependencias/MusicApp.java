package invdependencias;
// Clase de alto nivel que usa un reproductor de música

public class MusicApp {
    private MusicPlayer player; //Depende de la abstraccion, no de una implementacion concreta
    
    //Se le pasa cualquier clase que implemente MusicPlayer
    public MusicApp(MusicPlayer player) {
        this.player = player;
    }
    //Metodo principal que reproduce musica 
    public void playSong(String song) {
        player.play(song);
    }
}