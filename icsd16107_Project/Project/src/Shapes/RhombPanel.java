//Κωνσταντίνος Μαυροδής(321/2016107)
//Αθηνά Μηλιώτη(321/2016110)
package Shapes;

import static Game.Board.selected;
import java.awt.Color;
import java.awt.Graphics;

public class RhombPanel extends Shape {

    public RhombPanel(Color color) {
        //o rombos den exei prosanatolismo
        super(color, "normal");
    }
    
    public RhombPanel(Shape randomKarta) {
        super(randomKarta);
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (hidden) {
            //kane pali to panel galazio
            this.setBackground(Color.CYAN);
            //afairesai oti exei proigoumenos epilexthei
            selected = null;
        } else {
            g.setColor(color);
            int x[] = new int[]{0, this.getWidth() / 2, this.getWidth(), this.getWidth() / 2};
            int y[] = new int[]{this.getHeight() / 2, 0, this.getHeight() / 2, this.getHeight()};
            g.fillPolygon(x, y, 4);
            
            //ean den exei epilexthei alli karta epelexe autin
            if (selected == null) {
                selected = this;
            } else {
                //alliws an exei epilexthei elegxe an ginetai match me autin
                super.match(selected);
            }
        }
    }
}
