//ΚΩΝΣΤΑΝΤΙΝΟΣ ΜΑΥΡΟΔΗΣ (321/2016107)
//ΑΣΚΗΣΗ 4
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Main {

    static PlayList playList;
    static ArrayList<String> artists;
    static ArrayList<String> titles;
    static ArrayList<String> albums;

    public static void main(String[] args) {
        //δημιουργια λιστων για αποθήκευση στοιχείων κατά την ανάκτηση
        artists = new ArrayList<>();
        titles = new ArrayList<>();
        albums = new ArrayList<>();

        //δημιουργία νέας λίστας με τραγούδια 
        playList = new PlayList("Best Deep", "Deep House");
        //προσθήκη τραγουδιών στην λίστα
        playList.addSong(new Song("Tsili", "Will We Finally See The Light", "Will We Finally See The Light", 342));
        playList.addSong(new Song("Alex Hook", "Invisible", "AURA", 210));
        playList.addSong(new Song("Alex Hook", "Never Felt This Way", "AURA", 323));
        playList.addSong(new Song("Fairlight", "Sweet Harmony (Hip Deep Remix)", "House Chillout", 312));

        //εμφάνιση μενού
        while (true) {
            emfanisiMenu();
        }
    }

    private static void emfanisiMenu() {
        System.out.println("Epelexe leitourgia : ");
        System.out.println("1. Emfanisi tragoudiwn listas");
        System.out.println("2. Emfanisi kallitexnwn listas");
        System.out.println("3. Emfanisi album listas");
        System.out.println("4. Diorthwsi stoixwn listas");
        System.out.println("5. Anazitisi kai provoli tragoudiwn apo kallitexni");
        System.out.println("6. Anazitisi kai provoli tragoudiwn apo album");
        System.out.println("7. Diagrafi tragoudiou apo lista");
        System.out.println("0. Exodos");

        Scanner sc = new Scanner(System.in);
        String ep = sc.next();

        if (ep.equals("1")) {
            emfanisiTragoudiwn();
        } else if (ep.equals("2")) {
            emfanisiKallitexnwn();
        } else if (ep.equals("3")) {
            emfanisiAlbum();
        } else if (ep.equals("4")) {
            editList();
        } else if (ep.equals("5")) {
            searchArtist();
        } else if (ep.equals("6")) {
            searchAlbum();
        } else if (ep.equals("7")) {
            deleteSong();
        } else if (ep.equals("0")) {
            System.out.println("Bye!!");
            System.exit(0);
        }

    }

    private static void emfanisiTragoudiwn() {
        //προσπελαση ολων των τραγουδιων της λιστας
        for (Song s : playList.getLista()) {
            System.out.println(s);
        }
    }

    private static void emfanisiKallitexnwn() {
        for (Song s : playList.getLista()) {
            //παρε τον καλλιτεχνη
            String artistSong = s.getArtist();
            //αν ο καλλιτέχνης δεν εμπεριέχεται στην λίστα 
            //με αυτόν τον τρόπο αποφεύγονται διπλότυπα
            if (!artists.contains(artistSong)) {
                //τοποθέτησέ τον
                artists.add(artistSong);
            }
        }
        System.out.println("Καλλιτέχνες Λίστας : ");
        //εμφάνιση όλων των καλλιτεχνών της λίστας
        for (String art : artists) {
            System.out.println(art);
        }
    }

    private static void emfanisiAlbum() {
        for (Song s : playList.getLista()) {
            //παρε το αλμπουμ
            String albumSong = s.getAlbum();
            //αν το άλμπουμ δεν εμπεριέχεται στην λίστα 
            //με αυτόν τον τρόπο αποφεύγονται διπλότυπα
            if (!albums.contains(albumSong)) {
                //τοποθέτησέ το
                albums.add(albumSong);
            }
        }
        System.out.println("Aλμπουμς Λίστας : ");
        //εμφάνιση όλων των καλλιτεχνών της λίστας
        for (String alb : albums) {
            System.out.println(alb);
        }
    }

    private static void editList() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Dwse titlo tragoudiou : ");
        String title = sc.nextLine();

        for (Song s : playList.getLista()) {
            //ευρεση του τραγουδιου από την λίστα με βάση τον τίτλο
            if (s.getTitle().equals(title)) {
                System.out.println("Patiste:");
                System.out.println("1: Gia epe3ergasia titlou");
                System.out.println("2: Gia epe3ergasia kallitexni");
                System.out.println("3: Gia epe3ergasia album");

                String ep = sc.next();
                if (ep.equals("1")) {
                    //αλλαγή τίτλου τραγουδιού
                    System.out.println("Dwste neo titlo");
                    String newtitle = sc.next();
                    s.setTitle(newtitle);
                } else if (ep.equals("2")) {
                    //αλλαγή καλλιτεχνη τραγουδιού
                    System.out.println("Dwste neo kallitexni");
                    String newartist = sc.next();
                    s.setArtist(newartist);
                } else if (ep.equals("3")) {
                    //αλλαγή καλλιτεχνη τραγουδιού
                    System.out.println("Dwste neo album");
                    String newalbum = sc.next();
                    s.setAlbum(newalbum);
                }

            }
            
        }
        System.out.println("Den vrethike tragoudi me tetoio titlo!");
    }

    private static void deleteSong() {
        System.out.println("Dwste titlo tragoudiou pros diagrafi");
        Scanner sc = new Scanner(System.in);

        String title = sc.nextLine();
        //χρηση iterator για σωστη διαγραφή στοιχείου από την λίστα
        Iterator<Song> it = playList.getLista().iterator();

        while (it.hasNext()) {
            Song s = it.next();
            //ελεγχος τιτλου τραγουδιου και διαγραφή
            if (s.getTitle().equals(title)) {
                it.remove();
                System.out.println("OK!");
            }
        }
    }

    private static void searchAlbum() {
        System.out.println("Dwste album gia anazitisi");
        Scanner sc = new Scanner(System.in);
        //διαβασμα αλμπουμ
        String album = sc.nextLine();

        for (Song s : playList.getLista()) {
            //ελεγχος αν το τραγουδι υπαρχει στο αντιστοιχο αλμπουμ
            if (s.getAlbum().equals(album)) {
                System.out.println(s);
            }
        }
    }

    private static void searchArtist() {
        System.out.println("Dwste kallitexni gia anazitisi");
        Scanner sc = new Scanner(System.in);
        //διαβασμα καλλιτεχνη
        String kallitexnis = sc.nextLine();

        for (Song s : playList.getLista()) {
            //ελεγχος αν το τραγουδι εχει τον αντιστοιχο καλλιτεχνη
            if (s.getArtist().equals(kallitexnis)) {
                System.out.println(s);
            }
        }
    }

}
