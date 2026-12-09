//ΚΩΝΣΤΑΝΤΙΝΟΣ ΜΑΥΡΟΔΗΣ (321/2016107)
//ΑΣΚΗΣΗ 1
public class Main {

    public static void main(String[] args) {
        //Δημιουργία αντικειμένου οδόμετρου
        Odometro odo1 = new Odometro();
        
        //ρύθμιση απόδοσης του οδόμετρου
        odo1.rithmisiApodosis(5);
        
        //προσθήκη χιλιομέτρων στο οδόμετρο
        odo1.prosthikiTaxidiou(100);
        
        //εμφάνιση των λίτρων βενζίνης που καταναλώθηκε
        System.out.println("Η συνολική κατανάλωση βενζίνης για " + odo1.getApostasi() + "χλμ ήταν : "  + odo1.litraKatanalwsis());
        
        //μηδενισμός οδόμετρου
        odo1.midenismos();
        
        //επαναρύθμιση απόδοσης
        odo1.rithmisiApodosis(7);
        
        //προσθήκη χιλιομέτρων ταξιδιού
        odo1.prosthikiTaxidiou(200);
        
        //εμφάνιση των λίτρων βενζίνης που καταναλώθηκε
        System.out.println("Η συνολική κατανάλωση βενζίνης για " + odo1.getApostasi() + "χλμ ήταν : "  + odo1.litraKatanalwsis());
    }
}
