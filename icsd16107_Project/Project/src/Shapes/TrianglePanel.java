//Κωνσταντίνος Μαυροδής(321/2016107)
//Αθηνά Μηλιώτη(321/2016110)
package Shapes;

import static Game.Board.selected;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.geom.AffineTransform;

public class TrianglePanel extends Shape {

    public TrianglePanel(Color color, String rotation) {
        super(color, rotation);
        
    }

    public TrianglePanel(Shape randomKarta) {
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
            int x[] = null;
            int y[] = null;

            g.setColor(color);

            if (rotation.equals("normal")) {
                x = new int[]{20, this.getWidth() - 10, 20};
                y = new int[]{20, this.getHeight() - 10, this.getHeight() - 10};
            } else if (rotation.equals("mirror")) {
                x = new int[]{this.getWidth() - 10, this.getWidth() - 10, 20};
                y = new int[]{20, this.getHeight() - 10, this.getHeight() - 10};
            }
            Polygon rect2 = new Polygon(x, y, 3);
            g.fillPolygon(rect2);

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
