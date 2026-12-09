//Κωνσταντίνος Μαυροδής(321/2016107)
//Αθηνά Μηλιώτη(321/2016110)
package Shapes;

import static Game.Board.selected;
import java.awt.Color;
import java.awt.Graphics;

public class RectanglePanel extends Shape {

    public RectanglePanel(Color color, String rotation) {
        super(color, rotation);
    }

    public RectanglePanel(Shape randomKarta) {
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
            if (rotation.equals("normal")) {
                g.fillRect(10, 30, this.getWidth() - 20, this.getHeight() - 50);
            } else if (rotation.equals("mirror")) {
                g.fillRect(30, 10, this.getHeight() - 50, this.getWidth() - 20);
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

}
