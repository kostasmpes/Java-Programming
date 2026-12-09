//ΚΩΝΣΤΑΝΤΙΝΟΣ ΜΑΥΡΟΔΗΣ (321/2016107)
//ΑΣΚΗΣΗ 3
public class SimpleQuestion {
    private String question;
    private String answer;
    private int price;

    //constractor για την ερώτηση
    public SimpleQuestion(String question, String answer, int price) {
        this.question = question;
        this.answer = answer;
        this.price = price;
    }

    public String getQuestion() {
        return question;
    }

    public String getAnswer() {
        return answer;
    }

    public int getPrice() {
        return price;
    }
    
    
    
    
}
