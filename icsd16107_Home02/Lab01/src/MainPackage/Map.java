//ΚΩΝΣΤΑΝΤΙΝΟΣ ΜΑΥΡΟΔΗΣ(321/2016107)
//ΑΣΚΗΣΗ 1
package MainPackage;

import Animals.Ant;
import Animals.Beetle;
import Animals.Insect;
import java.util.HashMap;

public class Map {

    public static final int N = 20;
    public Insect table[][] = new Insect[N][N];
    public HashMap<Integer, Insect> insects = new HashMap<>();

    //upologizei to id tou entomou me vasi to x kai y
    //kathe thesi x kai y exei ena monadiko id (i 0,0 exei id 0, i 0,1 exei 1 kok)
    public static int getID(int x, int y) {
        return N * x + y;
    }

    public static int getXfromID(int ID) {
        return ID / N;
    }

    public static int getYfromID(int ID) {
        return ID % N;
    }

    public void insertInsect(Insect newInsect) {
        int ID = newInsect.getId();

        int x = getXfromID(ID);
        int y = getYfromID(ID);

        table[x][y] = newInsect;

    }

    public void showTable() {
        //πρώτη γραμμή του πλέγματος
        for (int i = 0; i < 20; i++) {
            System.out.print(".---");
        }
        System.out.println(".");

        //ενδιάμεσες γραμμές του πλέγματος με περιεχόμενο
        for (int i = 0; i < 19; i++) {
            for (int j = 0; j < 20; j++) {
                if (table[i][j] != null) {
                    System.out.print("| " + table[i][j] + " ");
                } else {
                    System.out.print("|   ");
                }
            }
            System.out.println("|");
            System.out.print(":");
            for (int j = 0; j < 19; j++) {
                System.out.print("---+");
            }
            System.out.println("---:");
        }
        for (int j = 0; j < 20; j++) {
            if (table[19][j] != null) {
                System.out.print("| " + table[19][j] + " ");
            } else {
                System.out.print("|   ");
            }

        }
        System.out.println("|");
        //τελευταία γραμμή του πλέγματος
        for (int i = 0; i < 20; i++) {
            System.out.print("'---");
        }
        System.out.println("'");

    }

    void moveAll(int round) {
        //kinisi olwn twn skathariwn
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                if (table[i][j] != null ){
                    if (table[i][j] instanceof Beetle){
                        //elegxe ton guro tou antikeimenou wste na min exei 
                        //xanakinithei auton ton guro
                        if (table[i][j].getRound()==round)
                        {
                            table[i][j].move(table);
                        }
                    }
                }
            }
        }
        
        //kinisi olwn twn murmigkiwn
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                if (table[i][j] != null ){
                    if (table[i][j] instanceof Ant){
                        //elegxe ton guro tou antikeimenou wste na min exei 
                        //xanakinithei auton ton guro
                        if (table[i][j].getRound()==round)
                        {
                            table[i][j].move(table);
                        }
                    }
                }
            }
        }
    }

}
