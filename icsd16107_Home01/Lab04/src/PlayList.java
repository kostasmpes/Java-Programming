//ΚΩΝΣΤΑΝΤΙΝΟΣ ΜΑΥΡΟΔΗΣ (321/2016107)
//ΑΣΚΗΣΗ 4
import java.util.ArrayList;

public class PlayList {

    private String name;
    private String description;
    private ArrayList<Song> lista;
    private int amount;

    public PlayList(String name, String description) {
        this.name = name;
        this.description = description;
        this.lista = new ArrayList<>();
        this.amount = 0;
    }
    
    public void addSong (Song song){
        lista.add(song);
    }

    public ArrayList<Song> getLista() {
        return lista;
    }
    
    

}
