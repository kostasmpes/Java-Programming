//ΚΩΝΣΤΑΝΤΙΝΟΣ ΜΑΥΡΟΔΗΣ(321/2016107)
//ΑΣΚΗΣΗ 1
package Animals;

import MainPackage.Map;
import java.util.Random;

public class Ant extends Insect {

    public Ant(Character ch, int Id) {
        super(ch, Id);
    }

    @Override
    public void move(Insect table[][]) {
        round++;
        moves++;
        Random rand = new Random();

        int x = Map.getXfromID(Id);
        int y = Map.getYfromID(Id);

        //tha kounithei i to x i to y
        int xOrY = rand.nextInt(2);

        int newX = x;
        int newY = y;

        //allaxe to x ean i metavliti einai 0
        if (xOrY == 0) {
            int moveX = rand.nextInt(2);
            if (moveX == 0) {
                newX = x + 1;
            } else {
                newX = x - 1;
            }
        } //alliws allaxe to y
        else if (xOrY == 1) {
            int movey = rand.nextInt(2);
            if (movey == 0) {
                newY = y + 1;
            } else {
                newY = y - 1;
            }
        }

        //ean eftase tis 3 kiniseis sunexomenes gennise neo murmigki
        if (moves == 3) {
            genesis(table);
            moves = 0;
        }

        //ean i nea thesi einai mi egkuri
        if (newX >= 20 || newX < 0 || newY >= 20 || newY < 0) {
            return;
        }

        if (table[newX][newY] == null) {
            //ean den iparxei tipota stin nea thesi metakinise to murmigki
            this.Id = Map.getID(newX, newY);

            //allaxe tin thesi tou ston pinaka
            table[newX][newY] = this;

            //tin proigoumeni tou thesi astin keni
            table[x][y] = null;
        }
    }

    @Override
    public void genesis(Insect[][] table) {
        int x = Map.getXfromID(Id);
        int y = Map.getYfromID(Id);
        int newX = x, newY = y;

        //elegxos gia eleutheri thesi ston pinaka
        if (x + 1 < 20) {
            if (table[x + 1][y] == null) {
                newX = x + 1;
            }
        } else if (x - 1 >= 0) {
            if (table[x - 1][y] == null) {
                newX = x - 1;
            }
        }
        else if (y + 1 < 20) {
            if (table[x][y + 1] == null) {
                newY = y + 1;
            }
        }
        else if (y - 1 >= 0) {
            if (table[x][y - 1] == null) {
                newY = y - 1;
            }
        }
        else return;
        
        System.out.println("Gennesis");
        //anaktisi id gia neo murmigki
        int id = Map.getID(newX, newY);

        //dimiourgia neou murmigkiou
        Ant ant = new Ant('o', id);
        
        ant.setRound(round);

        //allaxe tin thesi tou ston pinaka
        table[newX][newY] = ant;

    }

}
