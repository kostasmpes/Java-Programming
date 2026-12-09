//ΚΩΝΣΤΑΝΤΙΝΟΣ ΜΑΥΡΟΔΗΣ (321/2016107)
//ΑΣΚΗΣΗ 2
import java.util.Random;

public class CharacterTable {

    static void fillTableRandomly(char table[]) {
        //εύρεση μεγέθους πίνακα
        int N = table.length;
        //δημιουργία random αντικειμένου
        Random random = new Random();

        for (int i = 0; i < N; i++) {
            //παραγωγή τυχαίου αριθμού από 65 εως 90
            //και μετατροπή του αριθμού σε χαρακτήρα
            table[i] = (char) (65 + random.nextInt(26));
        }

    }

    static void printTableH(char table[]) {
        //εύρεση μεγέθους πίνακα
        int N = table.length;

        //επανάήψη για κάθε γράμμα του πίνακα
        for (int i = 0; i < N; i++) {
            System.out.print(table[i]);
        }
    }

    static void printTableV(char table[]) {
        //εύρεση μεγέθους πίνακα
        int N = table.length;

        //επανάήψη για κάθε γράμμα του πίνακα
        System.out.println();
        for (int i = 0; i < N; i++) {
            System.out.println(table[i]);
        }
    }

    static void swapValues(char table[], int c1, int c2) {
        char temp = table[c1];
        table[c1] = table[c2];
        table[c2] = temp;
    }

    static int LocationChar(char table[], char c) {
        //εύρεση μεγέθους πίνακα
        int N = table.length;

        //αναζήτηση του χαρακτήρα στον πίνακα
        for (int i = 0; i < N; i++) {
            if (table[i] == c) //επιστροφή της θέσης του γράμματος από τον πίνακα
            {
                return i;
            }
        }
        //σε περίπτωση που δεν βρεθεί επιστρέφει -1
        return -1;

    }

    static char[] cloneTable(char table[]) {
        //εύρεση μεγέθους πίνακα
        int N = table.length;

        //δημιουργία νέου πίνακα με το ίδιο μέγεθος
        char table2[] = new char[N];
        System.out.println();

        //αντιγραφή των στοιχείων του ενός πίνακα στον νέο
        for (int i = 0; i < N; i++) {
            table2[i] = table[i];
        }

        //επιστροφή του πίνακα
        return table2;
    }

    static char[] mergeTables(char table[], char table2[]) {
        //εύρεση μεγέθους πίνακα 1
        int N = table.length;

        //εύρεση μεγέθους πίνακα 2
        int N2 = table2.length;

        //δημιουργία πίνακα με μέγεθος
        char table3[] = new char[N + N2];
        System.out.println();

        //αντιγραφή του πρώτου πίνακα
        for (int i = 0; i < N; i++) {
            table3[i] = table[i];
        }

        //αντιγραφή του δεύτερου πίνακα
        for (int i = 0; i < N2; i++) {
            table3[N + i] = table[i];
        }
        return table3;
    }

    static String ConvertToString(char table[]) {
        //επιστροφή του πίνακα ως string
        return new String(table);
    }

    static String ConvertToString(char table[], int c1, int c2) {
        //νέος πίνακας για το κομμάτι που θέλουμε να επιστρέψουμε
        char table2[] = new char[c2 - c1 + 1];
        
        //παίρνουμε τα γράμματα από το c1 εώς το c2 και τα περνάμε στον table2
        for (int i=0; i<table2.length; i++){
            table2[i] = table[c1+i];
        }
        
        //επιστροφή του πίνακα ως string
        return new String(table2);
    }

}