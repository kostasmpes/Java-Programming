//ΚΩΝΣΤΑΝΤΙΝΟΣ ΜΑΥΡΟΔΗΣ (321/2016107)
//ΑΣΚΗΣΗ 2
public class Main {

    public static void main(String[] args) {
        //δημιουργία νέου πίνακα
        char table[] = new char[10];

        //γέμισμα του πίνακα με τυχαία γράμματα
        CharacterTable.fillTableRandomly(table);
        //εκτυπώνει τον πίνακα οριζόντια
        CharacterTable.printTableH(table);
        //εκτυπώνει τον πίνακα κάθετα
        CharacterTable.printTableV(table);
        //ανταλλαγή του πρώτου με του τελευταίου χαρακτήρα
        CharacterTable.swapValues(table, 0, table.length-1);
        CharacterTable.printTableH(table);
        //εμφάνιση θέσης για το γράμμα Ε
        System.out.println("\nH θέση του 'Ε' είναι " + CharacterTable.LocationChar(table, 'E'));
        char table2[] = new char[10];
        //αντιγραφή του πίνακα 
        table2 = CharacterTable.cloneTable(table);
        CharacterTable.printTableH(table);
        //συνένωση των δύο πινάκων σε καινούριο πίνακα
        char table3[] = CharacterTable.mergeTables(table, table2);
        CharacterTable.printTableH(table3);
        //μετατροπή του πίνακα σε String
        String s = CharacterTable.ConvertToString(table);
        System.out.println("");
        System.out.println(s);
        //μετατροπή του πίνακα σε String από την 2η έως την πρότελευταία θέση
        s= CharacterTable.ConvertToString(table, 1, table.length-2);
        System.out.println(s);
    }
}
