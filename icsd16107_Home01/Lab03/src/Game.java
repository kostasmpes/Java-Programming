//ΚΩΝΣΤΑΝΤΙΝΟΣ ΜΑΥΡΟΔΗΣ (321/2016107)
//ΑΣΚΗΣΗ 3
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Game {

    private ArrayList<SimpleQuestion> questionList;

    public Game() {
        questionList = new ArrayList<>();
        //γεμισμα λίστας
        fillList();

        //ανακάτεμα λίστας
        Collections.shuffle(questionList);

        //εναρξη παιχνιδιού
        start();
    }

    public void start() {

        int kerdosPaixti = 0;
        Scanner sc = new Scanner(System.in);
        String apantisi;
        System.out.println("============Enarxi paixnidiou===========\n");

        //για κάθε ερώτηση στην λίστα
        for (SimpleQuestion sq : questionList) {
            //εμφανιση ερωτησης στον χρηστη
            System.out.println(sq.getQuestion());

            //διαβασμα της απαντησης και μετατροπη γραμματων σε πεζά
            apantisi = sc.nextLine().toLowerCase();

            //ελεγχος αν η απαντηση του χρηστη ειναι σωστή
            if (apantisi.equals(sq.getAnswer().toLowerCase())) {
                System.out.println("Swsti apantisi! Kerdises " + sq.getPrice());
                //αυξηση κέρδους
                kerdosPaixti += sq.getPrice();
            } else {
                //εμφανιση απαντησης σε περιπτωση λαθους
                System.out.println("Lathos apantisi!");
                System.out.println("H swsti apantisi itan " + sq.getAnswer());
            }
        }

        if (kerdosPaixti > 0) {
            System.out.println("Sugxaritiria! Kerdises " + kerdosPaixti + " eurw!");
        } else {
            System.out.println("Lupamai, den kataferes na mazepseis kapoio poso!");
        }
    }

    public void fillList() {
        //εισαγωγή ερωτήσεων στην λίστα
        SimpleQuestion sq = new SimpleQuestion("Poios einai o mesos oros lexewn pou ekferei mia gunaika imerisiws (1500, 10.000, 20.000)", "20.000", 50);
        questionList.add(sq);

        SimpleQuestion sq2 = new SimpleQuestion("Poses tainies James Bond exoun guristei mexri simera? (12,19,26,32)", "26", 100);
        questionList.add(sq2);

        SimpleQuestion sq3 = new SimpleQuestion("To germaniko keik sokolatas katagetai apo..", "Hnwmenes Politeies", 200);
        questionList.add(sq3);

        SimpleQuestion sq4 = new SimpleQuestion("H ntomata einai frouto i laxaniko?", "frouto", 300);
        questionList.add(sq4);

        SimpleQuestion sq5 = new SimpleQuestion("Posa kila zigizei ena mixanokinito tis F1?", "Xilia", 500);
        questionList.add(sq5);

        SimpleQuestion sq6 = new SimpleQuestion("Ti pososto % megalwnoun oi kores twn matiwn mas otan koitame kapoion pou exoume erwteutei? (45, 63, 70, 90)", "45", 700);
        questionList.add(sq6);

        SimpleQuestion sq7 = new SimpleQuestion("Posa goal evale o Diego Maradona stin diarkeia tis karieras toy?(169, 293, 563, 1001)", "293", 1000);
        questionList.add(sq7);

        SimpleQuestion sq8 = new SimpleQuestion("Poia xronia travixtike i prwti fotografia ston kosmo? ", "1827", 2000);
        questionList.add(sq8);

        SimpleQuestion sq9 = new SimpleQuestion("Pote kikloforise to prwto Iphone?", "2007", 3000);
        questionList.add(sq9);

        SimpleQuestion sq10 = new SimpleQuestion("Pws onomazontai oi imeres me asunithisti kalokairia to deutero dekapenthimero tou Ianouariou?", "Alkionides", 150);
        questionList.add(sq10);

    }

}
