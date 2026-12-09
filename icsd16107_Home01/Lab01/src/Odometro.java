//ΚΩΝΣΤΑΝΤΙΝΟΣ ΜΑΥΡΟΔΗΣ (321/2016107)
//ΑΣΚΗΣΗ 1
public class Odometro {
    private float apostasi;
    private float katanalwsi;
    //ΚΩΝΣΤΑΝΤΙΝΟΣ ΜΑΥΡΟΔΗΣ (321/2016107)
    public void midenismos(){
        //θέτουμε απόσταση ίση με 0
        apostasi = 0;
    }
    
    public void rithmisiApodosis(float neaKatanalwsi){
        //αλλαγή τιμής κατανάλωσης
        katanalwsi = neaKatanalwsi;
    }
    
    public void prosthikiTaxidiou(float apostasiTaxidiou){
        //προσθήκη νέας απόστασης στην υπάρχουσα απόσταση
        apostasi = apostasi + apostasiTaxidiou;
    }
    
    public float litraKatanalwsis(){
        //αν η αποδοση ειναι 10 λιτρα στα 100χλμ, τότε στα 100χλμ θα έχει καταναλώσει 10 λίτρα. Δηλαδή (10/100) * 100 = 10
        float sunolo = apostasi * katanalwsi;
        return sunolo;
    }
    
    public float getApostasi(){
        return apostasi;
    }
    
}