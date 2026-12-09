//Κωνσταντίνος Μαυροδής(321/2016107)
//Αθηνά Μηλιώτη(321/2016110)
package Shapes;

import Game.Board;
import static Game.Board.selected;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class BalanderPanel extends Shape {

    public BalanderPanel() {
        //o balander tha exei panta xrwma mauro kai background kokkino
        //o balander den exei prosanatolismo
        super(Color.black, "normal");
        this.setBackground(Color.RED);
        repaint();
    }

    public BalanderPanel(Shape shape) {
        super(shape);
        this.setBackground(Color.RED);
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        if (hidden) {
            //kane pali to panel galazio
            this.setBackground(Color.CYAN);
            //afairesai oti exei proigoumenos epilexthei
            selected = null;
        } else {
            //these to xrwma pou zitise o xristis gia to sxima
            g.setColor(color);
            //these to font tou keimenou
            g.setFont(new Font("TimesRoman", Font.PLAIN, 55));
            //sxediase sto panel ena gramma B (gia ton balander)
            g.drawString("B", 20, 60);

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
