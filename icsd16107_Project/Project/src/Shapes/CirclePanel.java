//Κωνσταντίνος Μαυροδής(321/2016107)
//Αθηνά Μηλιώτη(321/2016110)
package Shapes;

import static Game.Board.selected;
import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JPanel;

public class CirclePanel extends Shape {

    public CirclePanel(Color color) {
        //o kuklos den exei prosanatolismo
        super(color, "normal");
        repaint();
    }

    public CirclePanel(Shape randomKarta) {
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
            g.fillOval(10, 10, this.getWidth() - 20, this.getHeight() - 20);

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
