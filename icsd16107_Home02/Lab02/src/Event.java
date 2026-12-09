//ΚΩΝΣΤΑΝΤΙΝΟΣ ΜΑΥΡΟΔΗΣ(321/2016107)
//ΑΣΚΗΣΗ 2
import java.util.ArrayList;
import java.util.List;

public class Event {
    private int eventId;
    private String titlos;
    private String eidos;
    private float kostos;
    List<Performance> performances;

    public Event(int eventId, String titlos, String eidos, float kostos, List<Performance> performances) {
        this.eventId = eventId;
        this.titlos = titlos;
        this.eidos = eidos;
        this.kostos = kostos;
        this.performances = performances;
    }

    public String getTitlos() {
        return titlos;
    }

    public int getEventId() {
        return eventId;
    }

    public float getKostos() {
        return kostos;
    }
    
    

    @Override
    public String toString() {
        return "Event{" + "eventId=" + eventId + ", titlos=" + titlos + ", eidos=" + eidos + ", kostos=" + kostos + ", performances=" + performances + '}';
    }
    
    
    
    
}