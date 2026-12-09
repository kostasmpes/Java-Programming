//Κωνσταντίνος Μαυροδής(321/2016107)
//Αθηνά Μηλιώτη(321/2016110)
package Game;


import javax.swing.JOptionPane;

public class Project {

    public static void main(String[] args) {
        //pinakas me tis diathesimes epiloges duskolias
        String options[] = new String[]{"Easy", "Medium", "Hard"};
        //Dialog gia to diavasma tou epipedou diskolias
        int epilogi = JOptionPane.showOptionDialog(null, "Παρακαλω δωσε επίπεδο δυσκολίας", "Επολογή δυσκολίας", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
        
        int size = 0;
        //ean i epilogi einai eukolo, to megethos tou tablo tha einai 5x5
        if (epilogi == 0){
            size = 5;
        }
        else if (epilogi == 1){
            size = 8;
        }
        else if (epilogi == 2){
            size = 10;
        }
        
        //dimiourgia tamplo me vasi to megethos epilogis
        Board board = new Board(size);
    }
    
}
