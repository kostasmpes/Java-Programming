//ΚΩΝΣΤΑΝΤΙΝΟΣ ΜΑΥΡΟΔΗΣ(321/2016107)
//ΑΣΚΗΣΗ 2
import java.util.Date;

public class Performance {
    private Date imerominia;
    private int theseis;

    public Performance(Date imerominia, int theseis) {
        this.imerominia = imerominia;
        this.theseis = theseis;
    }

    @Override
    public String toString() {
        return "Performance{" + "imerominia=" + imerominia + ", theseis=" + theseis + '}';
    }
    
    
    
    
}
