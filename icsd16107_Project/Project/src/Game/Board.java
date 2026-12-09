//Κωνσταντίνος Μαυροδής(321/2016107)
//Αθηνά Μηλιώτη(321/2016110)

package Game;

import Shapes.BalanderPanel;
import Shapes.CirclePanel;
import Shapes.RectanglePanel;
import Shapes.RhombPanel;
import Shapes.Shape;
import Shapes.SquarePanel;
import Shapes.TrianglePanel;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;
import static javax.swing.JFrame.EXIT_ON_CLOSE;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

//klassi pou anaparista to tamplo tou paixnidiou
public class Board {

    JFrame frame;
    //metavliti pou krataei ean exei epilexthei karta
    public static Shape selected = null;

    //to megethos tou board
    private int size;

    //Lista me diaforetika sximata
    ArrayList<Shape> shapes = new ArrayList<>();

    public Board(int size) {
        this.size = size;
        gemismaListas();

        
            drawBoard();
        
    }

    //sunartisi pou sxediazei to tamplo
    public void drawBoard()  {
        //dimiourgia frame gia tin emfanisi tou parathurou,
        //me diastaseis 700x700
        frame = new JFrame("Memory Game");
        frame.setSize(700, 700);
        //otan kleinei to parathuro theloume na termatizei to project
        frame.setDefaultCloseOperation(EXIT_ON_CLOSE);
        //pros8iki menu sto frame
        addFrameMenu();
//thetoume to frame orato ston xristi
        frame.setVisible(true);

        //dimiourgia panel gia tin omadopoiisi kai organwsi twn stoixeiwn
        JPanel panel = new JPanel();
        //topothetisi enos layout tupou pinaka sto panel me 
        //vasi to epipedo duskolias. kathe karta tou pinaka tha exei apostasi
        //2 me opoiadipote kontini karta
        panel.setLayout(new GridLayout(size, size, 2, 2));
        //topothetise to neo panel sto frame 
        frame.add(panel);

        //topothetisi panel se kathe mia thesi tou pinaka
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j = j + 2) {
                Random rand = new Random();
                //anaktisi tuxaias kartas apo tin lista kai antigrafi tis gia dimiourgia
                //duo newn kartwn
                Shape randomKarta = (Shape) shapes.get(rand.nextInt(shapes.size()));

                Shape karta = null, karta2 = null;
                if (randomKarta instanceof SquarePanel) {
                    karta = new SquarePanel(randomKarta);
                    karta2 = new SquarePanel(randomKarta);
                } else if (randomKarta instanceof RhombPanel) {
                    karta = new RhombPanel(randomKarta);
                    karta2 = new RhombPanel(randomKarta);
                } else if (randomKarta instanceof RectanglePanel) {
                    karta = new RectanglePanel(randomKarta);
                    karta2 = new RectanglePanel(randomKarta);
                } else if (randomKarta instanceof CirclePanel) {
                    karta = new CirclePanel(randomKarta);
                    karta2 = new CirclePanel(randomKarta);
                } else if (randomKarta instanceof TrianglePanel) {
                    karta = new TrianglePanel(randomKarta);
                    karta2 = new TrianglePanel(randomKarta);
                } else if (randomKarta instanceof BalanderPanel) {
                    karta = new BalanderPanel(randomKarta);
                    karta2 = new BalanderPanel(randomKarta);

                }
                //vale tin karta kai tin karta2 sto panel tou tamplo
                panel.add(karta);
                panel.add(karta2);
            }
        }

        //ananewse to panel wste na fainontai oi allages pou eginan
        //epanadiamorthwsi periexomenou
        panel.revalidate();
        //epanepikurwsh periexomenou
        panel.repaint();

    }

    private void addFrameMenu() {
        //dimiourgia mparas menou gia to parathuro
        JMenuBar menuBar = new JMenuBar();
        //dimiourgia menou gia to paixnidi
        JMenu gameMenu = new JMenu("Game");
        //dimiourgia menou pliroforiwn sxetika me to paixnidi
        JMenu about = new JMenu("About");

        JMenuItem newGame = new JMenuItem("Νέο Παιχνίδι");
        newGame.addActionListener((e) -> {
            new Board(size);
        });
        JMenuItem cancelGame = new JMenuItem("Ακύρωση Παιχνιδιού");
        cancelGame.addActionListener((e) -> {
            new Project();
        });
        JMenuItem infoPlayer = new JMenuItem("Στοιχεία Παίχτη");
        JMenuItem rekor = new JMenuItem("Εμφάνιση Ρεκόρ");
        JMenuItem exit = new JMenuItem("Έξοδος");
        exit.addActionListener(((e) -> {
            System.exit(0);
        }));

        gameMenu.add(newGame);
        gameMenu.add(cancelGame);
        gameMenu.add(infoPlayer);
        gameMenu.add(rekor);
        gameMenu.add(exit);
        
        
        JMenuItem gameInfo = new JMenuItem("Κανόνες Παιχνιδιού");
        gameInfo.addActionListener((e) -> {
            JOptionPane.showMessageDialog(null, "Απλά ταιριάχτε 2 όμοια σχήματα για να αφαιρεθούν");
        });
        
        JMenuItem creators = new JMenuItem("Σχετικά με δημιουργούς");
        creators.addActionListener((e) -> {
                  JOptionPane.showMessageDialog(null, "Αθηνά και Κωνσταντίνος");
      
        });

        
        about.add(gameInfo);
        about.add(creators);
        
        menuBar.add(gameMenu);
        menuBar.add(about);
        frame.setJMenuBar(menuBar);
    }

    public void gemismaListas() {
        shapes.add(new SquarePanel(Color.yellow));
        shapes.add(new SquarePanel(Color.red));
        shapes.add(new SquarePanel(Color.blue));
        shapes.add(new BalanderPanel());
        shapes.add(new CirclePanel(Color.yellow));
        shapes.add(new CirclePanel(Color.red));
        shapes.add(new RhombPanel(Color.red));
        shapes.add(new RhombPanel(Color.blue));
        shapes.add(new TrianglePanel(Color.blue, "mirror"));
        shapes.add(new TrianglePanel(Color.red, "normal"));
        shapes.add(new RectanglePanel(Color.red, "normal"));
        shapes.add(new RectanglePanel(Color.yellow, "mirror"));

    }
}
