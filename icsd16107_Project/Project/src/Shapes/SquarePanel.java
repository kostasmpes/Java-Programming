//Κωνσταντίνος Μαυροδής(321/2016107)
//Αθηνά Μηλιώτη(321/2016110)
package Shapes;

import static Game.Board.selected;
import java.awt.Color;
import java.awt.Graphics;

public class SquarePanel extends Shape {

    public SquarePanel(Color color) {
        //to tetragwno den exei prosanatolismo
        super(color, "normal");
    }

    public SquarePanel(Shape randomKarta) {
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
            //dimiourgia tetragwnou me x kai y enarxis kai platos kai mikos
            g.fillRect(10, 10, this.getWidth() - 20, this.getHeight() - 20);
        }

        //ean den exei epilexthei alli karta epelexe autin
        if (selected == null) {
            selected = this;
        } else {
            //alliws an exei epilexthei elegxe an ginetai match me autin
            super.match(selected);
        }
    }

}
