//ΚΩΝΣΤΑΝΤΙΝΟΣ ΜΑΥΡΟΔΗΣ(321/2016107)
//ΑΣΚΗΣΗ 2
import java.lang.reflect.Array;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Application {

    //Συνδεδεμένος χρήστης
    User loggedUser = null;
    //Λίστα με εγγεγραμένους χρήστες
    ArrayList<User> allUsers = new ArrayList<>();
    
    //Λίστα με τα events
    ArrayList<Event> allEvents = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    public Application() {
        //εισαγωγή admin
        allUsers.add(new Admin("admin", "12345"));
        while (true) {
            menu();
        }
    }

    //εμφλανιση βασικού μενού για τον χρήστη
    public void menu() {
        System.out.println("Choose an Option");
        System.out.println("1-Registration");
        System.out.println("2-Login");
        int userChoice = sc.nextInt();
        //εαν επιλέξει 1 εκτέλεσε εγγραφη στον χρήστη
        if (userChoice == 1) {
            userRegister();
            //εαν επιλέξει 2 εκτέλεσε σύνδεση στον χρήστη
        } else if (userChoice == 2) {
            userLogin();
        } else {
            System.out.println("Invalid Choice!");
        }
    }

    private void userRegister() {
        System.out.println("User Registration");
        sc.nextLine();
        System.out.println("Give your username : ");
        String username = sc.nextLine();
        //έλεγχος αν το username υπάρχει
        if (userExists(username)) {
            System.out.println("Username already registered!");
            return;
        }
        System.out.println("Give your password : ");
        String password = sc.nextLine();
        System.out.println("Give your name : ");
        String name = sc.nextLine();
        System.out.println("Give your surname : ");
        String surname = sc.nextLine();
        System.out.println("Give your address : ");
        String address = sc.nextLine();
        System.out.println("Give your age : ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.println("Give your credit card number : ");
        String credit = sc.nextLine();

        //δημιουργία νέου χρήστη
        RegisteredUser newUser = new RegisteredUser(username, password, name, surname, address, age, credit);
        //Προσθήκη του χρήστη στην λίστα
        allUsers.add(newUser);
    }

    private void userLogin() {
        sc.nextLine();
        System.out.println("Give username : ");
        String username = sc.nextLine();
        if (!userExists(username)) {
            System.out.println("User not exists");
            return;
        }
        System.out.println("Give password : ");
        String password = sc.nextLine();

        //πάρε τον συνδεδεμένο χρήστη
        loggedUser = checkCredentials(username, password);
        //εαν ο χρήστης που επιστράφηκε είναι κενός εμφάνισε μήνυμα λάθους
        if (loggedUser == null) {
            System.out.println("Wrong credentials!");
        } else if (loggedUser instanceof Admin) {
            System.out.println("Welcome back Admin");

            adminMenu();
        } else {
            System.out.println("Welcome back " + ((RegisteredUser) loggedUser).getName());
            loggedUserMenu();
        }

    }

    //έλεγχος για το αν το username υπάρχει ήδη στην λίστα
    //εγγεγραμένων χρηστών
    private boolean userExists(String username) {
        for (User user : allUsers) {
            if (user.getUsername().equals(username)) {
                return true;
            }
        }
        return false;
    }

    //έλεγξε εαν ο χρήστης υπάρχει στο σύστημα ώστε να τον επιστρέψει
    private User checkCredentials(String username, String password) {
        for (User user : allUsers) {
            //έλεγχος στοιχείων χρήστη
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                return user;
            }
        }
        //διαφορετικά επιστρέφει null
        return null;
    }

    private boolean deleteUser() {
        System.out.println("Are you sure? (y/n)");
        String ch = sc.next();
        //διαγραφή του χρήστη από την λίστα
        if (ch.equals("y")) {
            allUsers.remove(loggedUser);
            return true;
        }
        return false;
    }

    private void adminMenu() {
        System.out.println("============");
        System.out.println("1. New Event");
        System.out.println("2. Remove Event");
        System.out.println("3. Logout");
        System.out.println("============");
        int choice = sc.nextInt();
        if (choice == 1) {
            newEvent();
        } else if (choice == 2) {
            removeEvent();
        }
        else if (choice == 3){
            //αποσύνδεση του χρήστη
            logout();
            menu();
        }
    }

    //εμφάνιση κατηγοριών μενού χρήστη
    private void loggedUserMenu() {
        while (true) {
            System.out.println("============");
            System.out.println("1. User Menu");
            System.out.println("2. Event Menu");
            System.out.println("============");

            int choice = sc.nextInt();
            if (choice == 1) {
                userMenu();
            } else if (choice == 2) {
                eventMenu();
            } else {
                System.out.println("Wrong choice");
            }
        }
    }

    //εμφανιση μενου χρηστη για παραγγελια
    private void eventMenu() {
        System.out.println("===========");
        System.out.println("Event Menu");
        System.out.println("===========");
        
        System.out.println("1. Show Events");
        System.out.println("2. Order Event");
        System.out.println("3. Cancel Order");
      
        int choice = sc.nextInt();

        if (choice == 1){
            showEvents();
        }
        else if (choice == 2) {
            order();
        } else if (choice == 3) {
            cancelOrder();
        }
    }

    //emfanisi menu 
    private void userMenu() {
        System.out.println("1. Logout");
        System.out.println("2. Delete User");
        int choice = sc.nextInt();

        if (choice == 1) {
            logout();
            menu();
        } else if (choice == 2) {
            //εαν εγινε επιτυχως η διαγραφη αποσυνδεσε τον χρηστη
            //και επεστρεψε τον στο βασικο μενου
            if (deleteUser()){
                logout();
                menu();
            }
        }
    }

    private void logout() {
        //aposundeei ton xristi
        loggedUser = null;
    }

    private void newEvent() {
         Scanner sc = new Scanner(System.in);
       
        System.out.println("==========");
        System.out.println("New Event");
        System.out.println("==========");
        
        //εισαγωγή στοιχείων για το event
        
        System.out.println("Give event title : ");
        String title = sc.nextLine();
        System.out.println("Give genre : ");
        String genre = sc.nextLine();
        System.out.println("Give cost per ticket : ");
        float cost = sc.nextFloat();
        System.out.println("Give number of performances : ");
        int pers = sc.nextInt();
        System.out.println("Give the event id : ");
        int id = sc.nextInt();
        
        //dateformat για μετατροπη του string σε date
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yy");
        ArrayList<Performance> performances = new ArrayList<>();
        
        for (int i = 1; i <= pers; i++) {
            System.out.println("Give date of perfomance " + i);
            sc.nextLine();
            String perfDate = sc.nextLine();
            System.out.println("Give available seats");
            int seats = sc.nextInt();
            try {
                //προσθηκη της παραστασης στην λίστα με τις παραστασης
                performances.add(new Performance(sdf.parse(perfDate), seats));
            } catch (ParseException ex) {
                System.out.println("Wrong date format");
                //Μην δεχτεις την παρασταση ως αποδεκτη
                i--;
            }
        }
        //prosthiki tou event stin lista
        Event newev = new Event(allEvents.size()+1, title, genre, cost, performances);
        allEvents.add(newev);
    }

    private void removeEvent() {
        System.out.println("Give the event id : ");
        int id = sc.nextInt();
        //δημιουργία iterator για την διαγραφή του event
        Iterator <Event> itr = allEvents.iterator();
        
        //έλεγχος του event για το id που δώθηκε
        while(itr.hasNext()){
            Event event = itr.next();
            //εαν βρηκε τέτοιο id, διαγραφή του event
            if (event.getEventId() == id){
                itr.remove();
            }
        }
        
        
    }

    private void cancelOrder() {
   
    }

    private void order() {
        Scanner sc = new Scanner(System.in);
        //πάρε από τον χρήστη το event
        System.out.println("Give event title");
        String title = sc.nextLine();
        
        //εύρεση του event από τίτλο
        Event event = getByTitle(title);
        
        //διάβασμα της ημερομηνίας
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yy");
        System.out.println("Give date of performance");
        String date1 = sc.nextLine();
        
        //διάβασμα του αριθμού των εισιτηριων
        System.out.println("Give number of tickets");
        int ticks = sc.nextInt();
        
        System.out.println("Total cost = " + ticks * event.getKostos());
    }
    
    private Event getByTitle(String title){
        //εύρεση event με βάση τον τίτλο
         for (Event event : allEvents){
            if (event.getTitlos().equals(title))
                return event;
        }
        return null;
    }

    //εμφάνιση όλων των event
    private void showEvents() {
        for (Event event : allEvents){
            System.out.println(event);
        }
    }

}
