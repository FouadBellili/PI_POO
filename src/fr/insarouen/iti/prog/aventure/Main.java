package fr.insarouen.iti.prog.aventure;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Scanner;

import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;
import fr.insarouen.iti.prog.aventure.data.Enregistreur;
import fr.insarouen.iti.prog.aventure.data.EnregistreurBD;
import fr.insarouen.iti.prog.aventure.data.EnregistreurSerialisation;
import fr.insarouen.iti.prog.aventure.data.Lecteur;
import fr.insarouen.iti.prog.aventure.data.LecteurBD;
import fr.insarouen.iti.prog.aventure.data.LecteurCompil;
import fr.insarouen.iti.prog.aventure.data.LecteurDescription;
import fr.insarouen.iti.prog.aventure.data.LecteurSerialisation;

/**
 * Classe principale du jeu ITI aventure
 */
public class Main {
    private static String nomFichier;
    private static Lecteur lecteur=null;
    private static Enregistreur enregistreur=null;
    private static Simulateur simulateur=null;
    private static Monde monde=null;
    private static Collection<ConditionDeFin> conditionsDeFin=null;
    private static Scanner scanner = new Scanner(System.in);

    /**
     * Default constructor for the Main class.
	 * Only here to compile the documentation.
     */
    public Main() {}

	/**
	 * Programme principale du jeu.
	 * @param args arguments que l'on peut donner au lancement du Main.
	 */
    public static void main(String[] args) {
	while (true) {
	    System.out.println();
	    System.out.println(" ██╗ ████████╗ ██╗  █████╗  ██╗   ██╗ ███████╗ ███╗   ██╗ ████████╗ ██╗   ██╗ ██████╗  ███████╗");
	    System.out.println("  ██║ ╚══██╔══╝ ██║ ██╔══██╗ ██║   ██║ ██╔════╝ ████╗  ██║ ╚══██╔══╝ ██║   ██║ ██╔══██╗ ██╔════╝");
	    System.out.println(" ██║    ██║    ██║ ███████║ ██║   ██║ █████╗   ██╔██╗ ██║    ██║    ██║   ██║ ██████╔╝ █████╗  ");
	    System.out.println("██║    ██║    ██║ ██╔══██║ ╚██╗ ██╔╝ ██╔══╝   ██║╚██╗██║    ██║    ██║   ██║ ██╔══██╗ ██╔══╝  ");
	    System.out.println(" ██║    ██║    ██║ ██║  ██║  ╚████╔╝  ███████╗ ██║ ╚████║    ██║    ╚██████╔╝ ██║  ██║ ███████╗");
	    System.out.println(" ╚═╝    ╚═╝    ╚═╝ ╚═╝  ╚═╝   ╚═══╝   ╚══════╝ ╚═╝  ╚═══╝    ╚═╝     ╚═════╝  ╚═╝  ╚═╝ ╚══════╝");
	    System.out.println("The stagiaire was here");

	    System.out.println();
	    System.out.println("=== Menu principal ================================================================");
	    System.out.println("0/ jouer un tour");
	    System.out.println("1/ jouer jusqu'à la fin sans possibilité d'arrêter");
	    System.out.println("2/ charger fichier de description");
	    System.out.println("3/ sauvegarder une partie");
	    System.out.println("4/ charger une sauvegarde");
	    System.out.println("5/ sauvegarde une partie dans la BD");
        System.out.println("6/ charger une sauvegarde depuis la BD");
        System.out.println("7/ charger fichier structuré");
	    System.out.println("8/ quitter");
	    System.out.println("====================================================================================");
	    System.out.println();
	    try {
		switch (scanner.nextInt()) {
		case 0:
		    if (simulateur == null) {
			System.out.println("Vous n'avez pas de partie en cours");
		    } else {
			simulateur.executerUnTour();
		    }
		    break;
		case 1:
		    if (simulateur == null) {
			System.out.println("Vous n'avez pas de partie en cours");
		    } else {
			simulateur.executerJusquALaFin();
		    }
		    break;
		case 2:
		    chargerFichierDescription();
			break;
		case 3:
		    sauvegarderFichierSerialisation();
		    break;
		case 4:
		    chargerFichierSerialisation();
		    break;
        case 5:
            sauvegarderBD();
            break;
        case 6:
            chargerBD();
            break;
        case 7:
            chargerFichierStructure();
            break;
		case 8:
			System.out.println("███████╗ ██╗ ███╗   ██╗");
			System.out.println(" ██╔════╝ ██║ ████╗  ██║");
			System.out.println("  █████╗   ██║ ██╔██╗ ██║");
			System.out.println(" ██╔══╝   ██║ ██║╚██╗██║");
			System.out.println("██║      ██║ ██║ ╚████║");
			System.out.println(" ╚═╝      ╚═╝ ╚═╝  ╚═══╝");
		    scanner.close();
		    System.exit(1);
		    break;
		default:
		    System.err.println("Choisissez une valeur entre 1 et 5.");
		}
	    } catch (java.util.InputMismatchException e) {
		System.out.println("Saisie incorrecte");
		scanner.nextLine();
	    }
	}

    }

	/**
	 * Chargement d'une partie à partir d'un fichier de description d'initialisation.
	 */
    public static void chargerFichierDescription() {
	System.out.println("Chargement d'un fichier textuel de description");
	System.out.print("Veuillez saisir le nom du fichier : ");
	nomFichier = scanner.next();
	try {
	    lecteur = new LecteurDescription(new FileReader(nomFichier));
	    monde = lecteur.getMonde();
	    conditionsDeFin = lecteur.getConditionsDeFin();
	    simulateur = new Simulateur(monde, conditionsDeFin);
	} catch (Throwable e) {
	    lecteur = null;
	    System.err.println("La lecture de votre fichier a rencontré un problème");
	    System.err.println(String.format("---> %s ",e.getMessage()));
		e.printStackTrace();
	}
    }

	/**
	 * Sérialisation de la partie (sauvegarde).
	 */
    public static void sauvegarderFichierSerialisation() {
	    System.out.println("=== Sauvegarde de la partie en cours ===============================================");
	if (monde == null) {
	    System.out.println("=== Vous n'avez pas de partie en cours =============================================");
	} else {
	    System.out.print("Veuillez saisir le nom du fichier : ");
	    nomFichier = scanner.next();
	    try {
		enregistreur = new EnregistreurSerialisation(new ObjectOutputStream(new FileOutputStream(nomFichier)));
		enregistreur.enregistrer(monde,conditionsDeFin);
	    } catch (Throwable e) {
		enregistreur = null;
	    System.out.println("=== La sauvegarde a rencontré un problème ==========================================");
		System.err.println(String.format("---> %s ",e.getMessage()));
	    }
	}
    }

	/**
	 * Chargement d'une partie sérialisée.
	 */
    public static void chargerFichierSerialisation() {
	System.out.println("=== Chargement d'une sauvegarde ====================================================");
	System.out.print("Veuillez saisir le nom du fichier : ");
	nomFichier = scanner.next();
	try {
	    lecteur = new LecteurSerialisation(new ObjectInputStream(new FileInputStream(nomFichier)));
	    monde = lecteur.getMonde();
	    conditionsDeFin = lecteur.getConditionsDeFin();
	    simulateur = new Simulateur(monde, conditionsDeFin);
	} catch (Throwable e) {
	    lecteur = null;
		System.out.println("=== La lecture de votre fichier a rencontré un problème ============================");
	    System.err.println(e.getMessage());
	}
    }

    /**
	 * Chargement d'une partie de la bd.
	 */
    public static void chargerBD() {
		System.out.println("=== Chargement depuis la BD ========================================================");
        Connection conn = null;
        try {
            conn = DriverManager.getConnection("jdbc:postgresql://iti-pg.insa-rouen.fr:5432/grtt5", "grtt5", "grtt5");
        } catch (Throwable e) {
            lecteur = null;
			System.out.println("=== Connexion impossible à la base de donnée =======================================");
            System.err.println(e.getMessage());
            return;
        }

        try {
            lecteur = new LecteurBD(conn);
            monde = lecteur.getMonde();
            conditionsDeFin = lecteur.getConditionsDeFin();
            simulateur = new Simulateur(monde, new ArrayList<>());
        } catch (Throwable e) {
            lecteur = null;
			System.out.println("=== Erreur lors du chargement de la partie =============================================");
            System.err.println(e.getMessage());
        }
    }

    /**
	 * Sauvegarde d'une partie dans la bd.
	 */
    public static void sauvegarderBD(){
        if (monde == null) {
            System.out.println("Vous n'avez pas de partie en cours");
        } else {
            System.out.println("Sauvegarde dans la BD");
            try {
                Connection conn = DriverManager.getConnection("jdbc:postgresql://iti-pg.insa-rouen.fr:5432/grtt5", "grtt5", "grtt5");
                enregistreur = new EnregistreurBD(conn);
                enregistreur.enregistrer(monde, conditionsDeFin);

            } catch (Throwable e) {
                enregistreur = null;
                System.err.println("Connexion impossible à la base de donnée");
                System.err.println(e.getMessage());
            }
        }
    }

    /**
	 * Chargement d'une partie d'un fichier structuré.
	 */
    public static void chargerFichierStructure() {
        System.out.println("Chargement d'un fichier structuré");
        System.out.print("Veuillez saisir le nom du fichier : ");
        nomFichier = scanner.next();
        try {
            lecteur = new LecteurCompil(new FileReader(nomFichier));
            monde = lecteur.getMonde();
            conditionsDeFin = lecteur.getConditionsDeFin();
            simulateur = new Simulateur(monde, conditionsDeFin);
        } catch (Throwable e) {
            lecteur = null;
            System.err.println("La lecture de votre fichier a rencontré un problème");
            System.err.println(String.format("---> %s ",e.getMessage()));
            e.printStackTrace();
        }
        }
}
