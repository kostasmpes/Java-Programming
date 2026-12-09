//Κωνσταντίνος Μαυροδής(321/2016107)
//Αθηνά Μηλιώτη(321/2016110)
package Shapes;

import Game.Board;
import java.awt.Color;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.JPanel;

public class Shape extends JPanel implements MouseListener {

    //ola ta sximata periexoun ena xrwma
    protected Color color;
    //o prosanatolismos tou sximatos
    protected String rotation;
    //elegxei an i karta einai krummeni i oxi
    protected boolean hidden;

    public Shape(Color color, String rotation) {
        this.color = color;
        this.rotation = rotation;
        this.setBackground(Color.WHITE);
        hidden = true;

        //prosthiki listener sto panel gia akousma sto klick
        this.addMouseListener(this);
    }
    //copy constuctor
    //dimiourgia neou sximatos me idio xrwma kai prosanatolismo 
    public Shape(Shape newShape) {
        this.color = newShape.color;
        this.rotation = newShape.rotation;
        this.setBackground(Color.WHITE);
        hidden = true;

        //prosthiki listener sto panel gia akousma sto klick
        this.addMouseListener(this);
    }

    public void match(Shape shape2) {
        //elegxos klassis twn 2 sximatwn
        boolean sameClass = this.getClass().equals(shape2.getClass());
        //elegxos xrwmatos twn 2 sximatwn
        boolean sameColor = this.color.equals(shape2.color);
        //elegxos prosanatolismou twn 2 sximatwn
        boolean sameRotation = this.rotation.equals(shape2.rotation);

        //ean tairiazoun ta dio sximata i ena ek twn 2 einai mpalanter kai den einai i idia karta(patima ston eauto tis)
        if (sameClass || this instanceof BalanderPanel || shape2 instanceof BalanderPanel && this != shape2) {
            //ean tairiaxoun ta duo kanta mi orata
            this.setVisible(false);
            shape2.setVisible(false);

            //katharise tin metavliti selected
            Board.selected = null;
        }
        else{
            //katharise tin metavliti selected
            Board.selected = null;
            //xanakrupse tis kartes
            this.hidden = true;
            shape2.hidden = true;
            
            this.revalidate();
            this.repaint();
            
            shape2.revalidate();
            shape2.repaint();
            
            
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        //allaxe to an i karta einai krummeni i oxi
        hidden = !hidden;
        this.revalidate();
        this.repaint();
    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }

}
