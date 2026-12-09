//ΚΩΝΣΤΑΝΤΙΝΟΣ ΜΑΥΡΟΔΗΣ(321/2016107)
//ΑΣΚΗΣΗ 1
package MainPackage;

import Animals.Ant;
import Animals.Beetle;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Full2Ask1 {

    private static Random rand = new Random();
    private static ArrayList<Integer> ids = new ArrayList<>();
    //dimiourgia enos neou xarti
    private static Map map = new Map();

    public static void main(String[] args) {
        //dimiourgia olwn twn id kai topothetisi se mia lista
        for (int i = 0; i < 400; i++) {
            ids.add(i);
        }

        dimiourgiaSkathariwn();
        dimiourgiaMurmigkiwn();
        
        startMoving();
    }
    
    private static void startMoving(){
        Scanner scanner = new Scanner(System.in);
        int round = 0;
        while(true){
            map.showTable();
            System.out.println("Press Enter to continue");
            String input = scanner.nextLine();
            if (input.length()==0){
               map.moveAll(round);
               round++;
            }
        }
            
    }

    private static void dimiourgiaSkathariwn() {
        //dimiourgia 10 skathariwn
        for (int i = 0; i < 10; i++) {
            //tuxaios arithmos apo to megethos tis listas
            int id = rand.nextInt(ids.size());
            //dimiourgia neou entomou
            Beetle newBeetle = new Beetle('W', id);

            //eisagwgi tou entomou ston xarti
            map.insertInsect(newBeetle);
            //afairesi tou id apo tin lista
            ids.remove(id);
        }
    }

    private static void dimiourgiaMurmigkiwn() {
        //dimiourgia 60 murmigkiwn
        for (int i = 0; i < 60; i++) {
            //tuxaios arithmos apo to megethos tis listas
            int id = rand.nextInt(ids.size());

            Ant newAnt = new Ant('o', id);

            //eisagwgi tou entomou ston xarti
            map.insertInsect(newAnt);
            //afairesi tou id apo tin lista
            ids.remove(id);
        }
    }

}
