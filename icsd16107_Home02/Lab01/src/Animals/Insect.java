//ΚΩΝΣΤΑΝΤΙΝΟΣ ΜΑΥΡΟΔΗΣ(321/2016107)
//ΑΣΚΗΣΗ 1
package Animals;

import java.util.Random;


public abstract class Insect {

    int moves;
    int Id; //to id tou entomou ston xarti
    Character ch=new Character(' ');
    int round = 0;
    
    public Insect(Character ch, int Id) {
       this.ch = ch;
       this.Id = Id;
    }

    public int getId() {
        return Id;
    }

    public int getRound() {
        return round;
    }

    public void setRound(int round) {
        this.round = round;
    }
    
    public abstract void move(Insect table[][]) ;
    
    public abstract void genesis(Insect table[][]);
    

    @Override
    public String toString() {
        return  ch.toString();
    }
    
    
    
}
