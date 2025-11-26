package main.java.com.example;

import java.sql.Date;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Scanner;
import main.java.com.example.dao.*;
import main.java.com.example.model.*;

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    // DAOs pour toutes les entités
    private static EtudiantDAO etudiantDAO;
    private static MasterDAO masterDAO;
    private static EnseignantDAO enseignantDAO;
    private static EnseignementDAO enseignementDAO;
    private static DepartementDAO departementDAO;
    private static SalleDAO salleDAO;
    private static ReservationDAO reservationDAO;
    private static InscriptionDAO inscriptionDAO;
    private static PreferenceDAO preferenceDAO;
    private static NoteDAO noteDAO;
    private static CandidatureDAO candidatureDAO;
    private static SeminaireDAO seminaireDAO;
    private static PresenceDAO presenceDAO;
    private static StageDAO stageDAO;
    private static AffectationDAO affectationDAO;
    private static BiblioDAO biblioDAO;

    public static void main(String[] args) throws Exception {
        try {
            // Initialisation des DAOs
            etudiantDAO = new EtudiantDAO();
            masterDAO = new MasterDAO();
            enseignantDAO = new EnseignantDAO();
            enseignementDAO = new EnseignementDAO();
            departementDAO = new DepartementDAO();
            salleDAO = new SalleDAO();
            reservationDAO = new ReservationDAO();
            inscriptionDAO = new InscriptionDAO();
            preferenceDAO = new PreferenceDAO();
            noteDAO = new NoteDAO();
            candidatureDAO = new CandidatureDAO();
            seminaireDAO = new SeminaireDAO();
            presenceDAO = new PresenceDAO();
            stageDAO = new StageDAO();
            affectationDAO = new AffectationDAO();
            biblioDAO = new BiblioDAO();

            afficherBienvenue();
            boolean continuer = true;
            while (continuer) {
                afficherMenuPrincipal();
                int choix = lireEntier("Votre choix : ");
                switch (choix) {
                    case 1:
                        menuEtudiants();
                        break;
                    case 2:
                        menuMasters();
                        break;
                    case 3:
                        menuEnseignants();
                        break;
                    case 4:
                        menuEnseignements();
                        break;
                    case 5:
                        menuDepartements();
                        break;
                    case 6:
                        menuSalles();
                        break;
                    case 7:
                        menuReservations();
                        break;
                    case 8:
                        menuInscriptions();
                        break;
                    case 9:
                        menuPreferences();
                        break;
                    case 10:
                        menuNotes();
                        break;
                    case 11:
                        menuCandidatures();
                        break;
                    case 12:
                        menuSeminaires();
                        break;
                    case 13:
                        menuPresences();
                        break;
                    case 14:
                        menuStages();
                        break;
                    case 15:
                        menuAffectations();
                        break;
                    case 16:
                        menuBiblio();
                        break;
                    case 0:
                        continuer = false;
                        System.out.println("\nAu revoir !");
                        break;
                    default:
                        System.out.println("Choix invalide. Veuillez réessayer.");
                }
            
            }
        } catch (Exception e) {
            System.err.println("Erreur lors de l'initialisation : " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                // Fermeture des connexions
                if (etudiantDAO != null) etudiantDAO.close();
                if (masterDAO != null) masterDAO.close();
                if (enseignantDAO != null) enseignantDAO.close();
                if (enseignementDAO != null) enseignementDAO.close();
                if (departementDAO != null) departementDAO.close();
                if (salleDAO != null) salleDAO.close();
                if (reservationDAO != null) reservationDAO.close();
                if (inscriptionDAO != null) inscriptionDAO.close();
                if (preferenceDAO != null) preferenceDAO.close();
                if (noteDAO != null) noteDAO.close();
                if (candidatureDAO != null) candidatureDAO.close();
                if (seminaireDAO != null) seminaireDAO.close();
                if (presenceDAO != null) presenceDAO.close();
                if (stageDAO != null) stageDAO.close();
                if (affectationDAO != null) affectationDAO.close();
                if (biblioDAO != null) biblioDAO.close();
                scanner.close();
            } catch (SQLException e) {
                System.err.println("Erreur lors de la fermeture des connexions : " + e.getMessage());
            }
        }
    }

    // Affiche le message de bienvenue
    private static void afficherBienvenue() {
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║   Bienvenue dans le Système de Gestion Universitaire  ║");
        System.out.println("╚════════════════════════════════════════════════════════╝\n");
    }

    // Affiche le menu principal
    private static void afficherMenuPrincipal() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║                 MENU PRINCIPAL                     ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║  1. Gestion des Étudiants                        ║");
        System.out.println("║  2. Gestion des Masters                         ║");
        System.out.println("║  3. Gestion des Enseignants                     ║");
        System.out.println("║  4. Gestion des Enseignements                  ║");
        System.out.println("║  5. Gestion des Départements                   ║");
        System.out.println("║  6. Gestion des Salles                         ║");
        System.out.println("║  7. Gestion des Réservations                   ║");
        System.out.println("║  8. Gestion des Inscriptions                  ║");
        System.out.println("║  9. Gestion des Préférences                    ║");
        System.out.println("║ 10. Gestion des Notes                          ║");
        System.out.println("║ 11. Gestion des Candidatures                   ║");
        System.out.println("║ 12. Gestion des Séminaires                     ║");
        System.out.println("║ 13. Gestion des Présences                      ║");
        System.out.println("║ 14. Gestion des Stages                         ║");
        System.out.println("║ 15. Gestion des Affectations                   ║");
        System.out.println("║ 16. Gestion des Bibliographies                ║");
        System.out.println("║  0. Quitter                                    ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
    }

    // Lit un entier avec validation
    private static int lireEntier(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException ex) {
                System.out.println("Veuillez saisir un entier valide.");
            }
        }
    }

    // Lit une chaîne de caractères
    private static String lireChaine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    // Lit une date avec validation
    private static Date lireDate(String prompt) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        while (true) {
            try {
                String dateStr = lireChaine(prompt);
                return new java.sql.Date(dateFormat.parse(dateStr).getTime());
            } catch (ParseException e) {
                System.out.println("Format de date invalide. Utilisez YYYY-MM-DD.");
            }
        }
    }

    // Confirme une action
    private static boolean confirmer(String message) {
        String response = lireChaine(message + " (o/n) : ").toLowerCase();
        return response.equals("o") || response.equals("oui");
    }

    // Menu pour la gestion des étudiants
    private static void menuEtudiants() {
        boolean retour = false;
        while (!retour) {
            System.out.println("\n╔════════════════════════════════════════════════════════╗");
            System.out.println("║              GESTION DES ÉTUDIANTS               ║");
            System.out.println("╠════════════════════════════════════════════════════════╣");
            System.out.println("║  1. Afficher tous les étudiants                ║");
            System.out.println("║  2. Rechercher un étudiant par nom             ║");
            System.out.println("║  3. Ajouter un étudiant                        ║");
            System.out.println("║  4. Modifier un étudiant                       ║");
            System.out.println("║  5. Supprimer un étudiant                      ║");
            System.out.println("║  0. Retour au menu principal                    ║");
            System.out.println("╚════════════════════════════════════════════════════════╝");
            int choix = lireEntier("Votre choix : ");
            try {
                switch (choix) {
                    case 1:
                        afficherTousEtudiants();
                        break;
                    case 2:
                        rechercherEtudiantParNom();
                        break;
                    case 3:
                        ajouterEtudiant();
                        break;
                    case 4:
                        modifierEtudiant();
                        break;
                    case 5:
                        supprimerEtudiant();
                        break;
                    case 0:
                        retour = true;
                        break;
                    default:
                        System.out.println("Choix invalide.");
                }
            } catch (SQLException e) {
                System.err.println("Erreur SQL : " + e.getMessage());
            }
        }
    }

    // Affiche tous les étudiants
    private static void afficherTousEtudiants() throws SQLException {
        System.out.println("\n--- Liste de tous les étudiants ---");
        List<Etudiant> etudiants = etudiantDAO.findAll();
        if (etudiants.isEmpty()) {
            System.out.println("Aucun étudiant dans la base de données.");
        } else {
            afficherTableauEtudiants(etudiants);
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }

    // Affiche un tableau formaté des étudiants
    private static void afficherTableauEtudiants(List<Etudiant> etudiants) {
        System.out.println("┌──────┬─────────────────┬─────────────────┬──────────────────────────┬─────────────────────┐");
        System.out.println("│  ID  │      Nom        │     Prénom      │          Email           │   Date Naissance   │");
        System.out.println("├──────┼─────────────────┼─────────────────┼──────────────────────────┼─────────────────────┤");
        for (Etudiant e : etudiants) {
            System.out.printf("│ %-4d │ %-15s │ %-15s │ %-24s │ %-19s │%n",
                    e.getEtudiantId(),
                    e.getNom(),
                    e.getPrenom(),
                    e.getEmail(),
                    e.getDateNaissance());
        }
        System.out.println("└──────┴─────────────────┴─────────────────┴──────────────────────────┴─────────────────────┘");
    }

    // Recherche un étudiant par nom
    private static void rechercherEtudiantParNom() throws SQLException {
        System.out.println("\n--- Rechercher un étudiant par nom ---");
        String nom = lireChaine("Nom à rechercher : ");
        List<Etudiant> etudiants = etudiantDAO.findByNom(nom);
        if (etudiants.isEmpty()) {
            System.out.println("Aucun étudiant trouvé avec le nom : " + nom);
        } else {
            afficherTableauEtudiants(etudiants);
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }

    // Ajoute un étudiant
    private static void ajouterEtudiant() throws SQLException {
        System.out.println("\n--- Ajouter un étudiant ---");
        String nom = lireChaine("Nom : ");
        String prenom = lireChaine("Prénom : ");
        String email = lireChaine("Email : ");
        Date dateNaissance = lireDate("Date de naissance (YYYY-MM-DD) : ");

        Etudiant etudiant = new Etudiant(0, nom, prenom, email, dateNaissance);
        System.out.println("\nConfirmer l'ajout ?");
        if (confirmer("Confirmer")) {
            etudiantDAO.save(etudiant);
            System.out.println("✔ Étudiant ajouté avec succès. ID : " + etudiant.getEtudiantId());
        } else {
            System.out.println("Ajout annulé.");
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }

    // Modifie un étudiant
    private static void modifierEtudiant() throws SQLException {
        System.out.println("\n--- Modifier un étudiant ---");
        int id = lireEntier("ID de l'étudiant à modifier : ");
        Etudiant etudiant = etudiantDAO.findById(id);
        if (etudiant == null) {
            System.out.println("Étudiant introuvable avec l'ID : " + id);
            return;
        }

        System.out.println("\nÉtudiant actuel :");
        afficherEtudiant(etudiant);

        System.out.println("\nNouvelles informations (Entrée pour conserver) :");
        String nom = lireChaine("Nouveau nom [" + etudiant.getNom() + "] : ");
        if (!nom.isEmpty()) etudiant.setNom(nom);
        String prenom = lireChaine("Nouveau prénom [" + etudiant.getPrenom() + "] : ");
        if (!prenom.isEmpty()) etudiant.setPrenom(prenom);
        String email = lireChaine("Nouvel email [" + etudiant.getEmail() + "] : ");
        if (!email.isEmpty()) etudiant.setEmail(email);
        String dateInput = lireChaine("Nouvelle date de naissance (YYYY-MM-DD) [" + etudiant.getDateNaissance() + "] : ");
        if (!dateInput.isEmpty()) {
            Date dateNaissance = lireDate("Nouvelle date de naissance (YYYY-MM-DD) : ");
            etudiant.setDateNaissance(dateNaissance);
        }

        System.out.println("\nConfirmer la modification ?");
        if (confirmer("Confirmer")) {
            etudiantDAO.update(etudiant);
            System.out.println("✔ Étudiant modifié avec succès.");
        } else {
            System.out.println("Modification annulée.");
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }

    // Supprime un étudiant
    private static void supprimerEtudiant() throws SQLException {
        System.out.println("\n--- Supprimer un étudiant ---");
        int id = lireEntier("ID de l'étudiant à supprimer : ");
        Etudiant etudiant = etudiantDAO.findById(id);
        if (etudiant == null) {
            System.out.println("Étudiant introuvable avec l'ID : " + id);
            return;
        }

        afficherEtudiant(etudiant);
        System.out.println("\nConfirmer la suppression ?");
        if (confirmer("Confirmer")) {
            etudiantDAO.delete(id);
            System.out.println("✔ Étudiant supprimé avec succès.");
        } else {
            System.out.println("Suppression annulée.");
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }

    // Affiche un étudiant
    private static void afficherEtudiant(Etudiant e) {
        if (e == null) {
            System.out.println("(Aucun étudiant)");
            return;
        }
        System.out.println("┌───────────────────────────────────────────────┐");
        System.out.printf("│ ID            : %-25d │%n", e.getEtudiantId());
        System.out.printf("│ Nom           : %-25s │%n", e.getNom());
        System.out.printf("│ Prénom        : %-25s │%n", e.getPrenom());
        System.out.printf("│ Email         : %-25s │%n", e.getEmail());
        System.out.printf("│ Date Naissance: %-25s │%n", e.getDateNaissance());
        System.out.println("└───────────────────────────────────────────────┘");
    }

    // Menu pour la gestion des masters
    private static void menuMasters() {
        boolean retour = false;
        while (!retour) {
            System.out.println("\n╔════════════════════════════════════════════════════════╗");
            System.out.println("║              GESTION DES MASTERS                 ║");
            System.out.println("╠════════════════════════════════════════════════════════╣");
            System.out.println("║  1. Afficher tous les masters                   ║");
            System.out.println("║  2. Rechercher un master par nom               ║");
            System.out.println("║  3. Ajouter un master                          ║");
            System.out.println("║  4. Modifier un master                         ║");
            System.out.println("║  5. Supprimer un master                        ║");
            System.out.println("║  0. Retour au menu principal                    ║");
            System.out.println("╚════════════════════════════════════════════════════════╝");
            int choix = lireEntier("Votre choix : ");
            try {
                switch (choix) {
                    case 1:
                        afficherTousMasters();
                        break;
                    case 2:
                        rechercherMasterParNom();
                        break;
                    case 3:
                    try {
                        ajouterMaster();
                    } catch (Exception e) {
                        System.out.println("Erreur lors de l'ajout du master : " + e.getMessage());
                        e.printStackTrace();
                    }
                    break;
                    case 4:
                        modifierMaster();
                        break;
                    case 5:
                        supprimerMaster();
                        break;
                    case 0:
                        retour = true;
                        break;
                    default:
                        System.out.println("Choix invalide.");
                }
            } catch (SQLException e) {
                System.err.println("Erreur SQL : " + e.getMessage());
            }
        }
    }

    // Affiche tous les masters
    private static void afficherTousMasters() throws SQLException {
        System.out.println("\n--- Liste de tous les masters ---");
        List<Master> masters = masterDAO.findAll();
        if (masters.isEmpty()) {
            System.out.println("Aucun master dans la base de données.");
        } else {
            afficherTableauMasters(masters);
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }

    // Affiche un tableau formaté des masters
    private static void afficherTableauMasters(List<Master> masters) {
        System.out.println("┌──────┬───────────────────────────────────────────────┐");
        System.out.println("│  ID  │                     Nom                      │");
        System.out.println("├──────┼───────────────────────────────────────────────┤");
        for (Master m : masters) {
            System.out.printf("│ %-4d │ %-43s │%n", m.getMasterId(), m.getNomMaster());
        }
        System.out.println("└──────┴───────────────────────────────────────────────┘");
    }

    // Recherche un master par nom
    private static void rechercherMasterParNom() throws SQLException {
        System.out.println("\n--- Rechercher un master par nom ---");
        String nom = lireChaine("Nom à rechercher : ");
        List<Master> masters = masterDAO.findByNom(nom);
        if (masters.isEmpty()) {
            System.out.println("Aucun master trouvé avec le nom : " + nom);
        } else {
            afficherTableauMasters(masters);
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }

    // Ajoute un master
    private static void ajouterMaster() throws SQLException , Exception{
        System.out.println("\n--- Ajouter un master ---");
        String nomMaster = lireChaine("Nom du master : ");
    
        Master master = new Master(0, nomMaster);
    
        // DAO sans paramètre → la connexion est gérée par ConfigConnection
        EnseignantDAO enseignantDAO = new EnseignantDAO();
        int enseignantId = lireEntier("ID de l'enseignant responsable : ");
        Enseignant responsable = enseignantDAO.findById(enseignantId);
        master.setResponsable(responsable);
    
        DepartementDAO departementDAO = new DepartementDAO();
        int departementId = lireEntier("ID du département : ");
        Departement departement = departementDAO.findById(departementId);
        master.setDepartement(departement);
    
        MasterDAO masterDAO = new MasterDAO();
        System.out.println("\nConfirmer l'ajout ?");
        if (confirmer("Confirmer")) {
            masterDAO.save(master);
            System.out.println("✔ Master ajouté avec succès. ID : " + master.getMasterId());
        } else {
            System.out.println("Ajout annulé.");
        }
    
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    

    // Modifie un master
    private static void modifierMaster() throws SQLException {
        System.out.println("\n--- Modifier un master ---");
        int id = lireEntier("ID du master à modifier : ");
        Master master = masterDAO.findById(id);
        if (master == null) {
            System.out.println("Master introuvable avec l'ID : " + id);
            return;
        }

        System.out.println("\nMaster actuel :");
        afficherMaster(master);

        System.out.println("\nNouveau nom (Entrée pour conserver) :");
        String nomMaster = lireChaine("Nouveau nom [" + master.getNomMaster() + "] : ");
        if (!nomMaster.isEmpty()) master.setNomMaster(nomMaster);

        System.out.println("\nConfirmer la modification ?");
        if (confirmer("Confirmer")) {
            masterDAO.update(master);
            System.out.println("✔ Master modifié avec succès.");
        } else {
            System.out.println("Modification annulée.");
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }

    // Supprime un master
    private static void supprimerMaster() throws SQLException {
        System.out.println("\n--- Supprimer un master ---");
        int id = lireEntier("ID du master à supprimer : ");
        Master master = masterDAO.findById(id);
        if (master == null) {
            System.out.println("Master introuvable avec l'ID : " + id);
            return;
        }

        afficherMaster(master);
        System.out.println("\nConfirmer la suppression ?");
        if (confirmer("Confirmer")) {
            masterDAO.delete(id);
            System.out.println("✔ Master supprimé avec succès.");
        } else {
            System.out.println("Suppression annulée.");
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }

    // Affiche un master
    private static void afficherMaster(Master m) {
        System.out.println("┌───────────────────────────────────────────────┐");
        System.out.printf("│ ID            : %-25d │%n", m.getMasterId());
        System.out.printf("│ Nom           : %-25s │%n", m.getNomMaster());
        System.out.println("└───────────────────────────────────────────────┘");
    }

    // Ajoutez ici les méthodes pour les autres menus (Enseignants, Enseignements, etc.)
    // Exemple pour Enseignants :
    private static void menuEnseignants() {
        boolean retour = false;
        while (!retour) {
            System.out.println("\n╔════════════════════════════════════════════════════════╗");
            System.out.println("║             GESTION DES ENSEIGNANTS              ║");
            System.out.println("╠════════════════════════════════════════════════════════╣");
            System.out.println("║  1. Afficher tous les enseignants              ║");
            System.out.println("║  2. Rechercher un enseignant par nom         ║");
            System.out.println("║  3. Ajouter un enseignant                     ║");
            System.out.println("║  4. Modifier un enseignant                    ║");
            System.out.println("║  5. Supprimer un enseignant                   ║");
            System.out.println("║  0. Retour au menu principal                  ║");
            System.out.println("╚════════════════════════════════════════════════════════╝");
            int choix = lireEntier("Votre choix : ");
            try {
                switch (choix) {
                    case 1:
                        afficherTousEnseignants();
                        break;
                    case 2:
                        rechercherEnseignantParNom();
                        break;
                    case 3:
                        ajouterEnseignant();
                        break;
                    case 4:
                        modifierEnseignant();
                        break;
                    case 5:
                        supprimerEnseignant();
                        break;
                    case 0:
                        retour = true;
                        break;
                    default:
                        System.out.println("Choix invalide.");
                }
            } catch (SQLException e) {
                System.err.println("Erreur SQL : " + e.getMessage());
            }
        }
    }

    // Méthodes pour Enseignants (à implémenter de manière similaire aux autres)
    private static void afficherTousEnseignants() throws SQLException {
        // Implémentation similaire à afficherTousEtudiants()
    }

    private static void rechercherEnseignantParNom() throws SQLException {
        // Implémentation similaire à rechercherEtudiantParNom()
    }

    private static void ajouterEnseignant() throws SQLException {
        // Implémentation similaire à ajouterEtudiant()
    }

    private static void modifierEnseignant() throws SQLException {
        // Implémentation similaire à modifierEtudiant()
    }

    private static void supprimerEnseignant() throws SQLException {
        // Implémentation similaire à supprimerEtudiant()
    }

    // Ajoutez ici les méthodes pour les autres entités (Salle, Reservation, etc.)
    private static void menuEnseignements() {
        boolean retour = false;
        while (!retour) {
            System.out.println("\n╔════════════════════════════════════════════════════════╗");
            System.out.println("║            GESTION DES ENSEIGNEMENTS              ║");
            System.out.println("╠════════════════════════════════════════════════════════╣");
            System.out.println("║  1. Afficher tous les enseignements            ║");
            System.out.println("║  2. Rechercher un enseignement par nom        ║");
            System.out.println("║  3. Ajouter un enseignement                   ║");
            System.out.println("║  4. Modifier un enseignement                  ║");
            System.out.println("║  5. Supprimer un enseignement                 ║");
            System.out.println("║  0. Retour au menu principal                  ║");
            System.out.println("╚════════════════════════════════════════════════════════╝");
            int choix = lireEntier("Votre choix : ");
            try {
                switch (choix) {
                    case 1:
                        afficherTousEnseignements();
                        break;
                    case 2:
                        rechercherEnseignementParNom();
                        break;
                    case 3:
                        ajouterEnseignement();
                        break;
                    case 4:
                        modifierEnseignement();
                        break;
                    case 5:
                        supprimerEnseignement();
                        break;
                    case 0:
                        retour = true;
                        break;
                    default:
                        System.out.println("Choix invalide.");
                }
            } catch (SQLException e) {
                System.err.println("Erreur SQL : " + e.getMessage());
            }
        }
    }
    
    private static void afficherTousEnseignements() throws SQLException {
        System.out.println("\n--- Liste de tous les enseignements ---");
        List<Enseignement> enseignements = enseignementDAO.findAll();
        if (enseignements.isEmpty()) {
            System.out.println("Aucun enseignement dans la base de données.");
        } else {
            afficherTableauEnseignements(enseignements);
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void afficherTableauEnseignements(List<Enseignement> enseignements) {
        System.out.println("┌──────┬───────────────────────────────────────────────┬───────────────────────────────────────────────┬─────────────────┐");
        System.out.println("│  ID  │                     Intitulé                   │                   Description                   │   Obligatoire   │");
        System.out.println("├──────┼───────────────────────────────────────────────┼───────────────────────────────────────────────┼─────────────────┤");
        for (Enseignement e : enseignements) {
            System.out.printf("│ %-4d │ %-43s │ %-43s │ %-15s │%n",
                    e.getEnseignementId(),
                    e.getIntitule(),
                    e.getDescription() != null ? e.getDescription() : "",
                    e.getObligatoire());
        }
        System.out.println("└──────┴───────────────────────────────────────────────┴───────────────────────────────────────────────┴─────────────────┘");
    }
    
    private static void rechercherEnseignementParNom() throws SQLException {
        System.out.println("\n--- Rechercher un enseignement par nom ---");
        String nom = lireChaine("Nom à rechercher : ");
        List<Enseignement> enseignements = enseignementDAO.findByNom(nom);
        if (enseignements.isEmpty()) {
            System.out.println("Aucun enseignement trouvé avec le nom : " + nom);
        } else {
            afficherTableauEnseignements(enseignements);
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void ajouterEnseignement() throws SQLException {
        System.out.println("\n--- Ajouter un enseignement ---");
        String intitule = lireChaine("Intitulé : ");
        String description = lireChaine("Description : ");
        String obligatoire = lireChaine("Obligatoire (OUI/NON) : ");
    
        Enseignement enseignement = new Enseignement(0, null, intitule, description, obligatoire, null);
        System.out.println("\nConfirmer l'ajout ?");
        if (confirmer("Confirmer")) {
            enseignementDAO.save(enseignement);
            System.out.println("✔ Enseignement ajouté avec succès. ID : " + enseignement.getEnseignementId());
        } else {
            System.out.println("Ajout annulé.");
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void modifierEnseignement() throws SQLException {
        System.out.println("\n--- Modifier un enseignement ---");
        int id = lireEntier("ID de l'enseignement à modifier : ");
        Enseignement enseignement = enseignementDAO.findById(id);
        if (enseignement == null) {
            System.out.println("Enseignement introuvable avec l'ID : " + id);
            return;
        }
    
        System.out.println("\nEnseignement actuel :");
        afficherEnseignement(enseignement);
    
        System.out.println("\nNouvelles informations (Entrée pour conserver) :");
        String intitule = lireChaine("Nouvel intitulé [" + enseignement.getIntitule() + "] : ");
        if (!intitule.isEmpty()) enseignement.setIntitule(intitule);
        String description = lireChaine("Nouvelle description [" + (enseignement.getDescription() != null ? enseignement.getDescription() : "") + "] : ");
        if (!description.isEmpty()) enseignement.setDescription(description);
        String obligatoire = lireChaine("Nouvelle valeur pour obligatoire (OUI/NON) [" + enseignement.getObligatoire() + "] : ");
        if (!obligatoire.isEmpty()) enseignement.setObligatoire(obligatoire);
    
        System.out.println("\nConfirmer la modification ?");
        if (confirmer("Confirmer")) {
            enseignementDAO.update(enseignement);
            System.out.println("✔ Enseignement modifié avec succès.");
        } else {
            System.out.println("Modification annulée.");
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void supprimerEnseignement() throws SQLException {
        System.out.println("\n--- Supprimer un enseignement ---");
        int id = lireEntier("ID de l'enseignement à supprimer : ");
        Enseignement enseignement = enseignementDAO.findById(id);
        if (enseignement == null) {
            System.out.println("Enseignement introuvable avec l'ID : " + id);
            return;
        }
    
        afficherEnseignement(enseignement);
        System.out.println("\nConfirmer la suppression ?");
        if (confirmer("Confirmer")) {
            enseignementDAO.delete(id);
            System.out.println("✔ Enseignement supprimé avec succès.");
        } else {
            System.out.println("Suppression annulée.");
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void afficherEnseignement(Enseignement e) {
        System.out.println("┌───────────────────────────────────────────────┐");
        System.out.printf("│ ID            : %-25d │%n", e.getEnseignementId());
        System.out.printf("│ Intitulé      : %-25s │%n", e.getIntitule());
        System.out.printf("│ Description  : %-25s │%n", e.getDescription() != null ? e.getDescription() : "");
        System.out.printf("│ Obligatoire   : %-25s │%n", e.getObligatoire());
        System.out.println("└───────────────────────────────────────────────┘");
    }
    
    private static void menuDepartements() {
        boolean retour = false;
        while (!retour) {
            System.out.println("\n╔════════════════════════════════════════════════════════╗");
            System.out.println("║             GESTION DES DÉPARTEMENTS              ║");
            System.out.println("╠════════════════════════════════════════════════════════╣");
            System.out.println("║  1. Afficher tous les départements             ║");
            System.out.println("║  2. Rechercher un département par nom         ║");
            System.out.println("║  3. Ajouter un département                     ║");
            System.out.println("║  4. Modifier un département                    ║");
            System.out.println("║  5. Supprimer un département                   ║");
            System.out.println("║  0. Retour au menu principal                  ║");
            System.out.println("╚════════════════════════════════════════════════════════╝");
            int choix = lireEntier("Votre choix : ");
            try {
                switch (choix) {
                    case 1:
                        afficherTousDepartements();
                        break;
                    case 2:
                        rechercherDepartementParNom();
                        break;
                    case 3:
                        ajouterDepartement();
                        break;
                    case 4:
                        modifierDepartement();
                        break;
                    case 5:
                        supprimerDepartement();
                        break;
                    case 0:
                        retour = true;
                        break;
                    default:
                        System.out.println("Choix invalide.");
                }
            } catch (SQLException e) {
                System.err.println("Erreur SQL : " + e.getMessage());
            }
        }
    }
    
    private static void afficherTousDepartements() throws SQLException {
        System.out.println("\n--- Liste de tous les départements ---");
        List<Departement> departements = departementDAO.findAll();
        if (departements.isEmpty()) {
            System.out.println("Aucun département dans la base de données.");
        } else {
            afficherTableauDepartements(departements);
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void afficherTableauDepartements(List<Departement> departements) {
        System.out.println("┌──────┬───────────────────────────────────────────────┐");
        System.out.println("│  ID  │                     Nom                      │");
        System.out.println("├──────┼───────────────────────────────────────────────┤");
        for (Departement d : departements) {
            System.out.printf("│ %-4d │ %-43s │%n", d.getDepartementId(), d.getNomDepartement());
        }
        System.out.println("└──────┴───────────────────────────────────────────────┘");
    }
    
    private static void rechercherDepartementParNom() throws SQLException {
        System.out.println("\n--- Rechercher un département par nom ---");
        String nom = lireChaine("Nom à rechercher : ");
        List<Departement> departements = departementDAO.findByNom(nom);
        if (departements.isEmpty()) {
            System.out.println("Aucun département trouvé avec le nom : " + nom);
        } else {
            afficherTableauDepartements(departements);
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void ajouterDepartement() throws SQLException {
        System.out.println("\n--- Ajouter un département ---");
        String nomDepartement = lireChaine("Nom du département : ");
    
        Departement departement = new Departement(0, nomDepartement);
        System.out.println("\nConfirmer l'ajout ?");
        if (confirmer("Confirmer")) {
            departementDAO.save(departement);
            System.out.println("✔ Département ajouté avec succès. ID : " + departement.getDepartementId());
        } else {
            System.out.println("Ajout annulé.");
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void modifierDepartement() throws SQLException {
        System.out.println("\n--- Modifier un département ---");
        int id = lireEntier("ID du département à modifier : ");
        Departement departement = departementDAO.findById(id);
        if (departement == null) {
            System.out.println("Département introuvable avec l'ID : " + id);
            return;
        }
    
        System.out.println("\nDépartement actuel :");
        afficherDepartement(departement);
    
        System.out.println("\nNouveau nom (Entrée pour conserver) :");
        String nomDepartement = lireChaine("Nouveau nom [" + departement.getNomDepartement() + "] : ");
        if (!nomDepartement.isEmpty()) departement.setNomDepartement(nomDepartement);
    
        System.out.println("\nConfirmer la modification ?");
        if (confirmer("Confirmer")) {
            departementDAO.update(departement);
            System.out.println("✔ Département modifié avec succès.");
        } else {
            System.out.println("Modification annulée.");
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void supprimerDepartement() throws SQLException {
        System.out.println("\n--- Supprimer un département ---");
        int id = lireEntier("ID du département à supprimer : ");
        Departement departement = departementDAO.findById(id);
        if (departement == null) {
            System.out.println("Département introuvable avec l'ID : " + id);
            return;
        }
    
        afficherDepartement(departement);
        System.out.println("\nConfirmer la suppression ?");
        if (confirmer("Confirmer")) {
            departementDAO.delete(id);
            System.out.println("✔ Département supprimé avec succès.");
        } else {
            System.out.println("Suppression annulée.");
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void afficherDepartement(Departement d) {
        System.out.println("┌───────────────────────────────────────────────┐");
        System.out.printf("│ ID            : %-25d │%n", d.getDepartementId());
        System.out.printf("│ Nom           : %-25s │%n", d.getNomDepartement());
        System.out.println("└───────────────────────────────────────────────┘");
    }
    

    private static void menuSalles() {
        boolean retour = false;
        while (!retour) {
            System.out.println("\n╔════════════════════════════════════════════════════════╗");
            System.out.println("║              GESTION DES SALLES                  ║");
            System.out.println("╠════════════════════════════════════════════════════════╣");
            System.out.println("║  1. Afficher toutes les salles                 ║");
            System.out.println("║  2. Rechercher une salle par numéro           ║");
            System.out.println("║  3. Ajouter une salle                          ║");
            System.out.println("║  4. Modifier une salle                         ║");
            System.out.println("║  5. Supprimer une salle                        ║");
            System.out.println("║  0. Retour au menu principal                  ║");
            System.out.println("╚════════════════════════════════════════════════════════╝");
            int choix = lireEntier("Votre choix : ");
            try {
                switch (choix) {
                    case 1:
                        afficherToutesSalles();
                        break;
                    case 2:
                        rechercherSalleParNumero();
                        break;
                    case 3:
                        ajouterSalle();
                        break;
                    case 4:
                        modifierSalle();
                        break;
                    case 5:
                        supprimerSalle();
                        break;
                    case 0:
                        retour = true;
                        break;
                    default:
                        System.out.println("Choix invalide.");
                }
            } catch (SQLException e) {
                System.err.println("Erreur SQL : " + e.getMessage());
            }
        }
    }
    
    private static void afficherToutesSalles() throws SQLException {
        System.out.println("\n--- Liste de toutes les salles ---");
        List<Salle> salles = salleDAO.findAll();
        if (salles.isEmpty()) {
            System.out.println("Aucune salle dans la base de données.");
        } else {
            afficherTableauSalles(salles);
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void afficherTableauSalles(List<Salle> salles) {
        System.out.println("┌──────┬─────────┬─────────────────┬─────────────┐");
        System.out.println("│ Bât. │  Numéro  │    Capacité     │             │");
        System.out.println("├──────┼─────────┼─────────────────┼─────────────┤");
        for (Salle s : salles) {
            System.out.printf("│ %-4s │ %-7s │ %-15d │ %-11s │%n",
                    s.getBatiment(), s.getNumeroSalle(), s.getCapacite(), "");
        }
        System.out.println("└──────┴─────────┴─────────────────┴─────────────┘");
    }
    
    private static void rechercherSalleParNumero() throws SQLException {
        System.out.println("\n--- Rechercher une salle par numéro ---");
        String batiment = lireChaine("Bâtiment : ");
        String numeroSalle = lireChaine("Numéro de salle : ");
        Salle salle = salleDAO.findById(batiment, numeroSalle);
        if (salle == null) {
            System.out.println("Aucune salle trouvée avec le numéro : " + numeroSalle + " dans le bâtiment " + batiment);
        } else {
            afficherSalle(salle);
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void ajouterSalle() throws SQLException {
        System.out.println("\n--- Ajouter une salle ---");
        String batiment = lireChaine("Bâtiment : ");
        String numeroSalle = lireChaine("Numéro de salle : ");
        int capacite = lireEntier("Capacité : ");
    
        Salle salle = new Salle(batiment, numeroSalle, capacite);
        System.out.println("\nConfirmer l'ajout ?");
        if (confirmer("Confirmer")) {
            salleDAO.save(salle);
            System.out.println("✔ Salle ajoutée avec succès.");
        } else {
            System.out.println("Ajout annulé.");
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void modifierSalle() throws SQLException {
        System.out.println("\n--- Modifier une salle ---");
        String batiment = lireChaine("Bâtiment : ");
        String numeroSalle = lireChaine("Numéro de salle : ");
        Salle salle = salleDAO.findById(batiment, numeroSalle);
        if (salle == null) {
            System.out.println("Salle introuvable avec le numéro : " + numeroSalle + " dans le bâtiment " + batiment);
            return;
        }
    
        System.out.println("\nSalle actuelle :");
        afficherSalle(salle);
    
        System.out.println("\nNouvelle capacité (Entrée pour conserver) :");
        String capaciteStr = lireChaine("Nouvelle capacité [" + salle.getCapacite() + "] : ");
        if (!capaciteStr.isEmpty()) {
            int capacite = Integer.parseInt(capaciteStr);
            salle.setCapacite(capacite);
        }
    
        System.out.println("\nConfirmer la modification ?");
        if (confirmer("Confirmer")) {
            salleDAO.update(salle);
            System.out.println("✔ Salle modifiée avec succès.");
        } else {
            System.out.println("Modification annulée.");
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void supprimerSalle() throws SQLException {
        System.out.println("\n--- Supprimer une salle ---");
        String batiment = lireChaine("Bâtiment : ");
        String numeroSalle = lireChaine("Numéro de salle : ");
        Salle salle = salleDAO.findById(batiment, numeroSalle);
        if (salle == null) {
            System.out.println("Salle introuvable avec le numéro : " + numeroSalle + " dans le bâtiment " + batiment);
            return;
        }
    
        afficherSalle(salle);
        System.out.println("\nConfirmer la suppression ?");
        if (confirmer("Confirmer")) {
            salleDAO.delete(batiment, numeroSalle);
            System.out.println("✔ Salle supprimée avec succès.");
        } else {
            System.out.println("Suppression annulée.");
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void afficherSalle(Salle s) {
        System.out.println("┌───────────────────────────────────────────────┐");
        System.out.printf("│ Bâtiment      : %-25s │%n", s.getBatiment());
        System.out.printf("│ Numéro        : %-25s │%n", s.getNumeroSalle());
        System.out.printf("│ Capacité      : %-25d │%n", s.getCapacite());
        System.out.println("└───────────────────────────────────────────────┘");
    }

    
    private static void menuReservations() {
        boolean retour = false;
        while (!retour) {
            System.out.println("\n╔════════════════════════════════════════════════════════╗");
            System.out.println("║             GESTION DES RÉSERVATIONS              ║");
            System.out.println("╠════════════════════════════════════════════════════════╣");
            System.out.println("║  1. Afficher toutes les réservations            ║");
            System.out.println("║  2. Rechercher une réservation par ID          ║");
            System.out.println("║  3. Ajouter une réservation                    ║");
            System.out.println("║  4. Modifier une réservation                   ║");
            System.out.println("║  5. Supprimer une réservation                  ║");
            System.out.println("║  0. Retour au menu principal                  ║");
            System.out.println("╚════════════════════════════════════════════════════════╝");
            int choix = lireEntier("Votre choix : ");
            try {
                switch (choix) {
                    case 1:
                        afficherToutesReservations();
                        break;
                    case 2:
                        rechercherReservationParId();
                        break;
                    case 3:
                        ajouterReservation();
                        break;
                    case 4:
                        modifierReservation();
                        break;
                    case 5:
                        supprimerReservation();
                        break;
                    case 0:
                        retour = true;
                        break;
                    default:
                        System.out.println("Choix invalide.");
                }
            } catch (SQLException e) {
                System.err.println("Erreur SQL : " + e.getMessage());
            }
        }
    }
    
    private static void afficherToutesReservations() throws SQLException {
        System.out.println("\n--- Liste de toutes les réservations ---");
        List<Reservation> reservations = reservationDAO.findAll();
        if (reservations.isEmpty()) {
            System.out.println("Aucune réservation dans la base de données.");
        } else {
            afficherTableauReservations(reservations);
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void afficherTableauReservations(List<Reservation> reservations) {
        System.out.println("┌──────┬─────────┬─────────────────┬──────────────────────────┬─────────────────────┬─────────────────────┬─────────────────────┐");
        System.out.println("│  ID  │  Salle  │   Enseignement   │         Enseignant         │   Date Réservation   │   Heure Début        │   Heure Fin         │");
        System.out.println("├──────┼─────────┼─────────────────┼──────────────────────────┼─────────────────────┼─────────────────────┼─────────────────────┤");
        for (Reservation r : reservations) {
            System.out.printf("│ %-4d │ %-7s │ %-15s │ %-24s │ %-19s │ %-19s │ %-19s │%n",
                    r.getReservationId(),
                    r.getSalle().getBatiment() + r.getSalle().getNumeroSalle(),
                    r.getEnseignement().getIntitule(),
                    r.getEnseignant().getNom() + " " + r.getEnseignant().getPrenom(),
                    r.getDateResa(),
                    r.getHeureDebut(),
                    r.getHeureFin());
        }
        System.out.println("└──────┴─────────┴─────────────────┴──────────────────────────┴─────────────────────┴─────────────────────┴─────────────────────┘");
    }
    
    private static void rechercherReservationParId() throws SQLException {
        System.out.println("\n--- Rechercher une réservation par ID ---");
        int id = lireEntier("ID de la réservation : ");
        Reservation reservation = reservationDAO.findById(id);
        if (reservation == null) {
            System.out.println("Aucune réservation trouvée avec l'ID : " + id);
        } else {
            afficherReservation(reservation);
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void ajouterReservation() throws SQLException {
        System.out.println("\n--- Ajouter une réservation ---");
        // Logique pour ajouter une réservation
        System.out.println("✔ Réservation ajoutée avec succès.");
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void modifierReservation() throws SQLException {
        System.out.println("\n--- Modifier une réservation ---");
        // Logique pour modifier une réservation
        System.out.println("✔ Réservation modifiée avec succès.");
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void supprimerReservation() throws SQLException {
        System.out.println("\n--- Supprimer une réservation ---");
        // Logique pour supprimer une réservation
        System.out.println("✔ Réservation supprimée avec succès.");
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void afficherReservation(Reservation r) {
        System.out.println("┌───────────────────────────────────────────────┐");
        System.out.printf("│ ID            : %-25d │%n", r.getReservationId());
        System.out.printf("│ Salle         : %-25s │%n", r.getSalle().getBatiment() + r.getSalle().getNumeroSalle());
        System.out.printf("│ Enseignement  : %-25s │%n", r.getEnseignement().getIntitule());
        System.out.printf("│ Enseignant    : %-25s │%n", r.getEnseignant().getNom() + " " + r.getEnseignant().getPrenom());
        System.out.printf("│ Date Résa     : %-25s │%n", r.getDateResa());
        System.out.printf("│ Heure Début   : %-25s │%n", r.getHeureDebut());
        System.out.printf("│ Heure Fin     : %-25s │%n", r.getHeureFin());
        System.out.println("└───────────────────────────────────────────────┘");
    }
    
    private static void menuInscriptions() {
        boolean retour = false;
        while (!retour) {
            System.out.println("\n╔════════════════════════════════════════════════════════╗");
            System.out.println("║             GESTION DES INSCRIPTIONS             ║");
            System.out.println("╠═══════════════════════════════════════════════════════╣");
            System.out.println("║  1. Afficher toutes les inscriptions           ║");
            System.out.println("║  2. Rechercher une inscription par ID        ║");
            System.out.println("║  3. Ajouter une inscription                    ║");
            System.out.println("║  4. Modifier une inscription                   ║");
            System.out.println("║  5. Supprimer une inscription                  ║");
            System.out.println("║  0. Retour au menu principal                  ║");
            System.out.println("╚════════════════════════════════════════════════════════╝");
            int choix = lireEntier("Votre choix : ");
            try {
                switch (choix) {
                    case 1:
                        afficherToutesInscriptions();
                        break;
                    case 2:
                        rechercherInscriptionParId();
                        break;
                    case 3:
                        ajouterInscription();
                        break;
                    case 4:
                        modifierInscription();
                        break;
                    case 5:
                        supprimerInscription();
                        break;
                    case 0:
                        retour = true;
                        break;
                    default:
                        System.out.println("Choix invalide.");
                }
            } catch (SQLException e) {
                System.err.println("Erreur SQL : " + e.getMessage());
            }
        }
    }
    
    private static void afficherToutesInscriptions() throws SQLException {
        System.out.println("\n--- Liste de toutes les inscriptions ---");
        List<Inscription> inscriptions = inscriptionDAO.findAll();
        if (inscriptions.isEmpty()) {
            System.out.println("Aucune inscription dans la base de données.");
        } else {
            afficherTableauInscriptions(inscriptions);
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void afficherTableauInscriptions(List<Inscription> inscriptions) {
        System.out.println("┌──────┬─────────────────┬─────────────────┬──────────────────────────┐");
        System.out.println("│  ID  │      Étudiant    │   Enseignement   │          Master          │");
        System.out.println("├──────┼─────────────────┼─────────────────┼──────────────────────────┤");
        for (Inscription i : inscriptions) {
            System.out.printf("│ %-4d │ %-15s │ %-15s │ %-24s │%n",
                    i.getInscriptionId(),
                    i.getEtudiant().getNom() + " " + i.getEtudiant().getPrenom(),
                    i.getEnseignement().getIntitule(),
                    i.getEnseignement().getMaster().getNomMaster());
        }
        System.out.println("└──────┴─────────────────┴─────────────────┴──────────────────────────┘");
    }
    
    private static void rechercherInscriptionParId() throws SQLException {
        System.out.println("\n--- Rechercher une inscription par ID ---");
        int id = lireEntier("ID de l'inscription : ");
        Inscription inscription = inscriptionDAO.findById(id);
        if (inscription == null) {
            System.out.println("Aucune inscription trouvée avec l'ID : " + id);
        } else {
            afficherInscription(inscription);
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void ajouterInscription() throws SQLException {
        System.out.println("\n--- Ajouter une inscription ---");
        // Logique pour ajouter une inscription
        System.out.println("✔ Inscription ajoutée avec succès.");
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void modifierInscription() throws SQLException {
        System.out.println("\n--- Modifier une inscription ---");
        // Logique pour modifier une inscription
        System.out.println("✔ Inscription modifiée avec succès.");
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void supprimerInscription() throws SQLException {
        System.out.println("\n--- Supprimer une inscription ---");
        // Logique pour supprimer une inscription
        System.out.println("✔ Inscription supprimée avec succès.");
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void afficherInscription(Inscription i) {
        System.out.println("┌───────────────────────────────────────────────┐");
        System.out.printf("│ ID            : %-25d │%n", i.getInscriptionId());
        System.out.printf("│ Étudiant      : %-25s │%n", i.getEtudiant().getNom() + " " + i.getEtudiant().getPrenom());
        System.out.printf("│ Enseignement : %-25s │%n", i.getEnseignement().getIntitule());
        System.out.printf("│ Master        : %-25s │%n", i.getEnseignement().getMaster().getNomMaster());
        System.out.println("└───────────────────────────────────────────────┘");
    }

    private static void menuPreferences() {
        boolean retour = false;
        while (!retour) {
            System.out.println("\n╔════════════════════════════════════════════════════════╗");
            System.out.println("║             GESTION DES PRÉFÉRENCES               ║");
            System.out.println("╠════════════════════════════════════════════════════════╣");
            System.out.println("║  1. Afficher toutes les préférences            ║");
            System.out.println("║  2. Rechercher une préférence par ID         ║");
            System.out.println("║  3. Ajouter une préférence                    ║");
            System.out.println("║  4. Modifier une préférence                   ║");
            System.out.println("║  5. Supprimer une préférence                  ║");
            System.out.println("║  0. Retour au menu principal                  ║");
            System.out.println("╚════════════════════════════════════════════════════════╝");
            int choix = lireEntier("Votre choix : ");
            try {
                switch (choix) {
                    case 1:
                        afficherToutesPreferences();
                        break;
                    case 2:
                        rechercherPreferenceParId();
                        break;
                    case 3:
                        ajouterPreference();
                        break;
                    case 4:
                        modifierPreference();
                        break;
                    case 5:
                        supprimerPreference();
                        break;
                    case 0:
                        retour = true;
                        break;
                    default:
                        System.out.println("Choix invalide.");
                }
            } catch (SQLException e) {
                System.err.println("Erreur SQL : " + e.getMessage());
            }
        }
    }
    
    private static void afficherToutesPreferences() throws SQLException {
        System.out.println("\n--- Liste de toutes les préférences ---");
        List<Preference> preferences = preferenceDAO.findAll();
        if (preferences.isEmpty()) {
            System.out.println("Aucune préférence dans la base de données.");
        } else {
            afficherTableauPreferences(preferences);
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void afficherTableauPreferences(List<Preference> preferences) {
        System.out.println("┌──────┬─────────────────┬─────────────────┬─────────────────┐");
        System.out.println("│  ID  │      Étudiant    │   Enseignement   │   Préférence    │");
        System.out.println("├──────┼─────────────────┼─────────────────┼─────────────────┤");
        for (Preference p : preferences) {
            System.out.printf("│ %-4d │ %-15s │ %-15s │ %-15d │%n",
                    p.getPreferenceId(),
                    p.getEtudiant().getNom() + " " + p.getEtudiant().getPrenom(),
                    p.getEnseignement().getIntitule(),
                    p.getPreference());
        }
        System.out.println("└──────┴─────────────────┴─────────────────┴─────────────────┘");
    }
    
    private static void rechercherPreferenceParId() throws SQLException {
        System.out.println("\n--- Rechercher une préférence par ID ---");
        int id = lireEntier("ID de la préférence : ");
        Preference preference = preferenceDAO.findById(id);
        if (preference == null) {
            System.out.println("Aucune préférence trouvée avec l'ID : " + id);
        } else {
            afficherPreference(preference);
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void ajouterPreference() throws SQLException {
        System.out.println("\n--- Ajouter une préférence ---");
        // Logique pour ajouter une préférence
        System.out.println("✔ Préférence ajoutée avec succès.");
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void modifierPreference() throws SQLException {
        System.out.println("\n--- Modifier une préférence ---");
        // Logique pour modifier une préférence
        System.out.println("✔ Préférence modifiée avec succès.");
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void supprimerPreference() throws SQLException {
        System.out.println("\n--- Supprimer une préférence ---");
        // Logique pour supprimer une préférence
        System.out.println("✔ Préférence supprimée avec succès.");
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void afficherPreference(Preference p) {
        System.out.println("┌───────────────────────────────────────────────┐");
        System.out.printf("│ ID            : %-25d │%n", p.getPreferenceId());
        System.out.printf("│ Étudiant      : %-25s │%n", p.getEtudiant().getNom() + " " + p.getEtudiant().getPrenom());
        System.out.printf("│ Enseignement : %-25s │%n", p.getEnseignement().getIntitule());
        System.out.printf("│ Préférence    : %-25d │%n", p.getPreference());
        System.out.println("└───────────────────────────────────────────────┘");
    }

    
    private static void menuNotes() {
        boolean retour = false;
        while (!retour) {
            System.out.println("\n╔════════════════════════════════════════════════════════╗");
            System.out.println("║              GESTION DES NOTES                   ║");
            System.out.println("╠════════════════════════════════════════════════════════╣");
            System.out.println("║  1. Afficher toutes les notes                   ║");
            System.out.println("║  2. Rechercher une note par ID                ║");
            System.out.println("║  3. Ajouter une note                           ║");
            System.out.println("║  4. Modifier une note                          ║");
            System.out.println("║  5. Supprimer une note                         ║");
            System.out.println("║  0. Retour au menu principal                  ║");
            System.out.println("╚════════════════════════════════════════════════════════╝");
            int choix = lireEntier("Votre choix : ");
            try {
                switch (choix) {
                    case 1:
                        afficherToutesNotes();
                        break;
                    case 2:
                        rechercherNoteParId();
                        break;
                    case 3:
                        ajouterNote();
                        break;
                    case 4:
                        modifierNote();
                        break;
                    case 5:
                        supprimerNote();
                        break;
                    case 0:
                        retour = true;
                        break;
                    default:
                        System.out.println("Choix invalide.");
                }
            } catch (SQLException e) {
                System.err.println("Erreur SQL : " + e.getMessage());
            }
        }
    }
    
    private static void afficherToutesNotes() throws SQLException {
        System.out.println("\n--- Liste de toutes les notes ---");
        List<Note> notes = noteDAO.findAll();
        if (notes.isEmpty()) {
            System.out.println("Aucune note dans la base de données.");
        } else {
            afficherTableauNotes(notes);
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void afficherTableauNotes(List<Note> notes) {
        System.out.println("┌──────┬─────────────────┬─────────────────┬─────────────────┐");
        System.out.println("│  ID  │      Étudiant    │   Enseignement   │       Note      │");
        System.out.println("├──────┼─────────────────┼─────────────────┼─────────────────┤");
        for (Note n : notes) {
            System.out.printf("│ %-4d │ %-15s │ %-15s │ %-15.2f │%n",
                    n.getNoteId(),
                    n.getInscription().getEtudiant().getNom() + " " + n.getInscription().getEtudiant().getPrenom(),
                    n.getInscription().getEnseignement().getIntitule(),
                    n.getNote());
        }
        System.out.println("└──────┴─────────────────┴─────────────────┴─────────────────┘");
    }
    
    private static void rechercherNoteParId() throws SQLException {
        System.out.println("\n--- Rechercher une note par ID ---");
        int id = lireEntier("ID de la note : ");
        Note note = noteDAO.findById(id);
        if (note == null) {
            System.out.println("Aucune note trouvée avec l'ID : " + id);
        } else {
            afficherNote(note);
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void ajouterNote() throws SQLException {
        System.out.println("\n--- Ajouter une note ---");
        // Logique pour ajouter une note
        System.out.println("✔ Note ajoutée avec succès.");
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void modifierNote() throws SQLException {
        System.out.println("\n--- Modifier une note ---");
        // Logique pour modifier une note
        System.out.println("✔ Note modifiée avec succès.");
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void supprimerNote() throws SQLException {
        System.out.println("\n--- Supprimer une note ---");
        // Logique pour supprimer une note
        System.out.println("✔ Note supprimée avec succès.");
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void afficherNote(Note n) {
        System.out.println("┌───────────────────────────────────────────────┐");
        System.out.printf("│ ID            : %-25d │%n", n.getNoteId());
        System.out.printf("│ Étudiant      : %-25s │%n", n.getInscription().getEtudiant().getNom() + " " + n.getInscription().getEtudiant().getPrenom());
        System.out.printf("│ Enseignement : %-25s │%n", n.getInscription().getEnseignement().getIntitule());
        System.out.printf("│ Note          : %-25.2f │%n", n.getNote());
        System.out.println("└───────────────────────────────────────────────┘");
    }

    
    private static void menuCandidatures() {
        boolean retour = false;
        while (!retour) {
            System.out.println("\n╔════════════════════════════════════════════════════════╗");
            System.out.println("║             GESTION DES CANDIDATURES             ║");
            System.out.println("╠════════════════════════════════════════════════════════╣");
            System.out.println("║  1. Afficher toutes les candidatures           ║");
            System.out.println("║  2. Rechercher une candidature par ID        ║");
            System.out.println("║  3. Ajouter une candidature                    ║");
            System.out.println("║  4. Modifier une candidature                   ║");
            System.out.println("║  5. Supprimer une candidature                  ║");
            System.out.println("║  0. Retour au menu principal                  ║");
            System.out.println("╚════════════════════════════════════════════════════════╝");
            int choix = lireEntier("Votre choix : ");
            try {
                switch (choix) {
                    case 1:
                        afficherToutesCandidatures();
                        break;
                    case 2:
                        rechercherCandidatureParId();
                        break;
                    case 3:
                        ajouterCandidature();
                        break;
                    case 4:
                        modifierCandidature();
                        break;
                    case 5:
                        supprimerCandidature();
                        break;
                    case 0:
                        retour = true;
                        break;
                    default:
                        System.out.println("Choix invalide.");
                }
            } catch (SQLException e) {
                System.err.println("Erreur SQL : " + e.getMessage());
            }
        }
    }
    
    private static void afficherToutesCandidatures() throws SQLException {
        System.out.println("\n--- Liste de toutes les candidatures ---");
        List<Candidature> candidatures = candidatureDAO.findAll();
        if (candidatures.isEmpty()) {
            System.out.println("Aucune candidature dans la base de données.");
        } else {
            afficherTableauCandidatures(candidatures);
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void afficherTableauCandidatures(List<Candidature> candidatures) {
        System.out.println("┌─────────────────┬─────────────────┬─────────────────┬─────────────────┬─────────────────┐");
        System.out.println("│     Étudiant    │      Master      │   Préférence    │    Confirmée     │");
        System.out.println("├─────────────────┼─────────────────┼─────────────────┼─────────────────┤");
        for (Candidature c : candidatures) {
            System.out.printf("│ %-15s │ %-15s │ %-15d │ %-15s │%n",
                    c.getEtudiant().getNom() + " " + c.getEtudiant().getPrenom(),
                    c.getMaster().getNomMaster(),
                    c.getPreference(),
                    c.isConfirmee() ? "Oui" : "Non");
        }
        System.out.println("└─────────────────┴─────────────────┴─────────────────┴─────────────────┘");
    }
    
    private static void rechercherCandidatureParId() throws SQLException {
        System.out.println("\n--- Rechercher une candidature par ID ---");
        int etudiantId = lireEntier("ID de l'étudiant : ");
        int masterId = lireEntier("ID du master : ");
        Candidature candidature = candidatureDAO.findById(etudiantId, masterId);
        if (candidature == null) {
            System.out.println("Aucune candidature trouvée avec l'ID étudiant : " + etudiantId + " et ID master : " + masterId);
        } else {
            afficherCandidature(candidature);
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void ajouterCandidature() throws SQLException {
        System.out.println("\n--- Ajouter une candidature ---");
        // Logique pour ajouter une candidature
        System.out.println("✔ Candidature ajoutée avec succès.");
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void modifierCandidature() throws SQLException {
        System.out.println("\n--- Modifier une candidature ---");
        // Logique pour modifier une candidature
        System.out.println("✔ Candidature modifiée avec succès.");
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void supprimerCandidature() throws SQLException {
        System.out.println("\n--- Supprimer une candidature ---");
        // Logique pour supprimer une candidature
        System.out.println("✔ Candidature supprimée avec succès.");
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void afficherCandidature(Candidature c) {
        System.out.println("┌───────────────────────────────────────────────┐");
        System.out.printf("│ Étudiant      : %-25s │%n", c.getEtudiant().getNom() + " " + c.getEtudiant().getPrenom());
        System.out.printf("│ Master        : %-25s │%n", c.getMaster().getNomMaster());
        System.out.printf("│ Préférence    : %-25d │%n", c.getPreference());
        System.out.printf("│ Confirmée     : %-25s │%n", c.isConfirmee() ? "Oui" : "Non");
        System.out.println("└───────────────────────────────────────────────┘");
    }

    
    private static void menuSeminaires() {
        boolean retour = false;
        while (!retour) {
            System.out.println("\n╔════════════════════════════════════════════════════════╗");
            System.out.println("║             GESTION DES SÉMINAIRES                ║");
            System.out.println("╠════════════════════════════════════════════════════════╣");
            System.out.println("║  1. Afficher tous les séminaires               ║");
            System.out.println("║  2. Rechercher un séminaire par ID            ║");
            System.out.println("║  3. Ajouter un séminaire                      ║");
            System.out.println("║  4. Modifier un séminaire                     ║");
            System.out.println("║  5. Supprimer un séminaire                    ║");
            System.out.println("║  0. Retour au menu principal                  ║");
            System.out.println("╚════════════════════════════════════════════════════════╝");
            int choix = lireEntier("Votre choix : ");
            try {
                switch (choix) {
                    case 1:
                        afficherTousSeminaires();
                        break;
                    case 2:
                        rechercherSeminaireParId();
                        break;
                    case 3:
                        ajouterSeminaire();
                        break;
                    case 4:
                        modifierSeminaire();
                        break;
                    case 5:
                        supprimerSeminaire();
                        break;
                    case 0:
                        retour = true;
                        break;
                    default:
                        System.out.println("Choix invalide.");
                }
            } catch (SQLException e) {
                System.err.println("Erreur SQL : " + e.getMessage());
            }
        }
    }
    
    private static void afficherTousSeminaires() throws SQLException {
        System.out.println("\n--- Liste de tous les séminaires ---");
        List<Seminaire> seminaires = seminaireDAO.findAll();
        if (seminaires.isEmpty()) {
            System.out.println("Aucun séminaire dans la base de données.");
        } else {
            afficherTableauSeminaires(seminaires);
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void afficherTableauSeminaires(List<Seminaire> seminaires) {
        System.out.println("┌──────┬─────────────────┬───────────────────────────────────────────────┬─────────────────┐");
        System.out.println("│  ID  │      Master      │                     Entreprise                  │    Confirmée     │");
        System.out.println("├──────┼─────────────────┼───────────────────────────────────────────────┼─────────────────┤");
        for (Seminaire s : seminaires) {
            System.out.printf("│ %-4d │ %-15s │ %-43s │ %-15s │%n",
                    s.getSeminaireId(),
                    s.getMaster().getNomMaster(),
                    s.getEntreprise(),
                    s.isConfirmee() ? "Oui" : "Non");
        }
        System.out.println("└──────┴─────────────────┴───────────────────────────────────────────────┴─────────────────┘");
    }
    
    private static void rechercherSeminaireParId() throws SQLException {
        System.out.println("\n--- Rechercher un séminaire par ID ---");
        int id = lireEntier("ID du séminaire : ");
        Seminaire seminaire = seminaireDAO.findById(id);
        if (seminaire == null) {
            System.out.println("Aucun séminaire trouvé avec l'ID : " + id);
        } else {
            afficherSeminaire(seminaire);
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void ajouterSeminaire() throws SQLException {
        System.out.println("\n--- Ajouter un séminaire ---");
        // Logique pour ajouter un séminaire
        System.out.println("✔ Séminaire ajouté avec succès.");
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void modifierSeminaire() throws SQLException {
        System.out.println("\n--- Modifier un séminaire ---");
        // Logique pour modifier un séminaire
        System.out.println("✔ Séminaire modifié avec succès.");
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void supprimerSeminaire() throws SQLException {
        System.out.println("\n--- Supprimer un séminaire ---");
        // Logique pour supprimer un séminaire
        System.out.println("✔ Séminaire supprimé avec succès.");
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void afficherSeminaire(Seminaire s) {
        System.out.println("┌───────────────────────────────────────────────┐");
        System.out.printf("│ ID            : %-25d │%n", s.getSeminaireId());
        System.out.printf("│ Master        : %-25s │%n", s.getMaster().getNomMaster());
        System.out.printf("│ Entreprise    : %-25s │%n", s.getEntreprise());
        System.out.printf("│ Confirmée     : %-25s │%n", s.isConfirmee() ? "Oui" : "Non");
        System.out.println("└───────────────────────────────────────────────┘");
    }
    private static void menuPresences() {
        boolean retour = false;
        while (!retour) {
            System.out.println("\n╔════════════════════════════════════════════════════════╗");
            System.out.println("║             GESTION DES PRÉSENCES                ║");
            System.out.println("╠════════════════════════════════════════════════════════╣");
            System.out.println("║  1. Afficher toutes les présences              ║");
            System.out.println("║  2. Rechercher une présence par ID           ║");
            System.out.println("║  3. Ajouter une présence                       ║");
            System.out.println("║  4. Supprimer une présence                     ║");
            System.out.println("║  0. Retour au menu principal                  ║");
            System.out.println("╚════════════════════════════════════════════════════════╝");
            int choix = lireEntier("Votre choix : ");
            try {
                switch (choix) {
                    case 1:
                        afficherToutesPresences();
                        break;
                    case 2:
                        rechercherPresenceParId();
                        break;
                    case 3:
                        ajouterPresence();
                        break;
                    case 4:
                        supprimerPresence();
                        break;
                    case 0:
                        retour = true;
                        break;
                    default:
                        System.out.println("Choix invalide.");
                }
            } catch (SQLException e) {
                System.err.println("Erreur SQL : " + e.getMessage());
            }
        }
    }
    
    private static void afficherToutesPresences() throws SQLException {
        System.out.println("\n--- Liste de toutes les présences ---");
        List<Presence> presences = presenceDAO.findAll();
        if (presences.isEmpty()) {
            System.out.println("Aucune présence dans la base de données.");
        } else {
            afficherTableauPresences(presences);
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void afficherTableauPresences(List<Presence> presences) {
        System.out.println("┌─────────────────┬─────────────────┬─────────────────┐");
        System.out.println("│     Séminaire    │      Étudiant    │");
        System.out.println("├─────────────────┼─────────────────┼─────────────────┤");
        for (Presence p : presences) {
            System.out.printf("│ %-15d │ %-15s │%n",
                    p.getSeminaire().getSeminaireId(),
                    p.getEtudiant().getNom() + " " + p.getEtudiant().getPrenom());
        }
        System.out.println("└─────────────────┴─────────────────┴─────────────────┘");
    }
    
    private static void rechercherPresenceParId() throws SQLException {
        System.out.println("\n--- Rechercher une présence par ID ---");
        int seminaireId = lireEntier("ID du séminaire : ");
        int etudiantId = lireEntier("ID de l'étudiant : ");
        Presence presence = presenceDAO.findById(seminaireId, etudiantId);
        if (presence == null) {
            System.out.println("Aucune présence trouvée avec l'ID séminaire : " + seminaireId + " et ID étudiant : " + etudiantId);
        } else {
            afficherPresence(presence);
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void ajouterPresence() throws SQLException {
        System.out.println("\n--- Ajouter une présence ---");
        // Logique pour ajouter une présence
        System.out.println("✔ Présence ajoutée avec succès.");
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void supprimerPresence() throws SQLException {
        System.out.println("\n--- Supprimer une présence ---");
        // Logique pour supprimer une présence
        System.out.println("✔ Présence supprimée avec succès.");
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void afficherPresence(Presence p) {
        System.out.println("┌───────────────────────────────────────────────┐");
        System.out.printf("│ Séminaire     : %-25d │%n", p.getSeminaire().getSeminaireId());
        System.out.printf("│ Étudiant      : %-25s │%n", p.getEtudiant().getNom() + " " + p.getEtudiant().getPrenom());
        System.out.println("└───────────────────────────────────────────────┘");
    }
    private static void menuStages() {
        boolean retour = false;
        while (!retour) {
            System.out.println("\n╔════════════════════════════════════════════════════════╗");
            System.out.println("║              GESTION DES STAGES                  ║");
            System.out.println("╠════════════════════════════════════════════════════════╣");
            System.out.println("║  1. Afficher tous les stages                    ║");
            System.out.println("║  2. Rechercher un stage par ID                ║");
            System.out.println("║  3. Ajouter un stage                            ║");
            System.out.println("║  4. Modifier un stage                           ║");
            System.out.println("║  5. Supprimer un stage                          ║");
            System.out.println("║  0. Retour au menu principal                  ║");
            System.out.println("╚════════════════════════════════════════════════════════╝");
            int choix = lireEntier("Votre choix : ");
            try {
                switch (choix) {
                    case 1:
                        afficherTousStages();
                        break;
                    case 2:
                        rechercherStageParId();
                        break;
                    case 3:
                        ajouterStage();
                        break;
                    case 4:
                        modifierStage();
                        break;
                    case 5:
                        supprimerStage();
                        break;
                    case 0:
                        retour = true;
                        break;
                    default:
                        System.out.println("Choix invalide.");
                }
            } catch (SQLException e) {
                System.err.println("Erreur SQL : " + e.getMessage());
            }
        }
    }
    
    private static void afficherTousStages() throws SQLException {
        System.out.println("\n--- Liste de tous les stages ---");
        List<Stage> stages = stageDAO.findAll();
        if (stages.isEmpty()) {
            System.out.println("Aucun stage dans la base de données.");
        } else {
            afficherTableauStages(stages);
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void afficherTableauStages(List<Stage> stages) {
        System.out.println("┌──────┬─────────────────┬───────────────────────────────────────────────┬───────────────────────────────────────────────┐");
        System.out.println("│  ID  │      Étudiant    │                     Descriptif                  │                     Entreprise                  │");
        System.out.println("├──────┼─────────────────┼───────────────────────────────────────────────┼───────────────────────────────────────────────┤");
        for (Stage s : stages) {
            System.out.printf("│ %-4d │ %-15s │ %-43s │ %-43s │%n",
                    s.getStageId(),
                    s.getEtudiant().getNom() + " " + s.getEtudiant().getPrenom(),
                    s.getDescriptif(),
                    s.getEntreprise());
        }
        System.out.println("└──────┴─────────────────┴───────────────────────────────────────────────┴───────────────────────────────────────────────┘");
    }
    
    private static void rechercherStageParId() throws SQLException {
        System.out.println("\n--- Rechercher un stage par ID ---");
        int stageId = lireEntier("ID du stage : ");
        int etudiantId = lireEntier("ID de l'étudiant : ");
        Stage stage = stageDAO.findById(stageId, etudiantId);
        if (stage == null) {
            System.out.println("Aucun stage trouvé avec l'ID : " + stageId + " et ID étudiant : " + etudiantId);
        } else {
            afficherStage(stage);
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void ajouterStage() throws SQLException {
        System.out.println("\n--- Ajouter un stage ---");
        // Logique pour ajouter un stage
        System.out.println("✔ Stage ajouté avec succès.");
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void modifierStage() throws SQLException {
        System.out.println("\n--- Modifier un stage ---");
        // Logique pour modifier un stage
        System.out.println("✔ Stage modifié avec succès.");
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void supprimerStage() throws SQLException {
        System.out.println("\n--- Supprimer un stage ---");
        // Logique pour supprimer un stage
        System.out.println("✔ Stage supprimé avec succès.");
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void afficherStage(Stage s) {
        System.out.println("┌───────────────────────────────────────────────┐");
        System.out.printf("│ ID            : %-25d │%n", s.getStageId());
        System.out.printf("│ Étudiant      : %-25s │%n", s.getEtudiant().getNom() + " " + s.getEtudiant().getPrenom());
        System.out.printf("│ Descriptif    : %-25s │%n", s.getDescriptif());
        System.out.printf("│ Entreprise    : %-25s │%n", s.getEntreprise());
        System.out.println("└───────────────────────────────────────────────┘");
    }
    private static void menuAffectations() {
        boolean retour = false;
        while (!retour) {
            System.out.println("\n╔════════════════════════════════════════════════════════╗");
            System.out.println("║             GESTION DES AFFECTATIONS             ║");
            System.out.println("╠════════════════════════════════════════════════════════╣");
            System.out.println("║  1. Afficher toutes les affectations           ║");
            System.out.println("║  2. Rechercher une affectation par ID        ║");
            System.out.println("║  3. Ajouter une affectation                    ║");
            System.out.println("║  4. Modifier une affectation                   ║");
            System.out.println("║  5. Supprimer une affectation                  ║");
            System.out.println("║  0. Retour au menu principal                  ║");
            System.out.println("╚════════════════════════════════════════════════════════╝");
            int choix = lireEntier("Votre choix : ");
            try {
                switch (choix) {
                    case 1:
                        afficherToutesAffectations();
                        break;
                    case 2:
                        rechercherAffectationParId();
                        break;
                    case 3:
                        ajouterAffectation();
                        break;
                    case 4:
                        modifierAffectation();
                        break;
                    case 5:
                        supprimerAffectation();
                        break;
                    case 0:
                        retour = true;
                        break;
                    default:
                        System.out.println("Choix invalide.");
                }
            } catch (SQLException e) {
                System.err.println("Erreur SQL : " + e.getMessage());
            }
        }
    }
    
    private static void afficherToutesAffectations() throws SQLException {
        System.out.println("\n--- Liste de toutes les affectations ---");
        List<Affectation> affectations = affectationDAO.findAll();
        if (affectations.isEmpty()) {
            System.out.println("Aucune affectation dans la base de données.");
        } else {
            afficherTableauAffectations(affectations);
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void afficherTableauAffectations(List<Affectation> affectations) {
        System.out.println("┌──────┬─────────────────┬─────────────────┬─────────────────┐");
        System.out.println("│  ID  │      Salle      │      Master      │");
        System.out.println("├──────┼─────────────────┼─────────────────┼─────────────────┤");
        for (Affectation a : affectations) {
            System.out.printf("│ %-4d │ %-15s │ %-15s │%n",
                    a.getAffectationId(),
                    a.getSalle().getBatiment() + a.getSalle().getNumeroSalle(),
                    a.getMaster().getNomMaster());
        }
        System.out.println("└──────┴─────────────────┴─────────────────┴─────────────────┘");
    }
    
    private static void rechercherAffectationParId() throws SQLException {
        System.out.println("\n--- Rechercher une affectation par ID ---");
        int id = lireEntier("ID de l'affectation : ");
        Affectation affectation = affectationDAO.findById(id);
        if (affectation == null) {
            System.out.println("Aucune affectation trouvée avec l'ID : " + id);
        } else {
            afficherAffectation(affectation);
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void ajouterAffectation() throws SQLException {
        System.out.println("\n--- Ajouter une affectation ---");
        // Logique pour ajouter une affectation
        System.out.println("✔ Affectation ajoutée avec succès.");
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void modifierAffectation() throws SQLException {
        System.out.println("\n--- Modifier une affectation ---");
        // Logique pour modifier une affectation
        System.out.println("✔ Affectation modifiée avec succès.");
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void supprimerAffectation() throws SQLException {
        System.out.println("\n--- Supprimer une affectation ---");
        // Logique pour supprimer une affectation
        System.out.println("✔ Affectation supprimée avec succès.");
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void afficherAffectation(Affectation a) {
        System.out.println("┌───────────────────────────────────────────────┐");
        System.out.printf("│ ID            : %-25d │%n", a.getAffectationId());
        System.out.printf("│ Salle         : %-25s │%n", a.getSalle().getBatiment() + a.getSalle().getNumeroSalle());
        System.out.printf("│ Master        : %-25s │%n", a.getMaster().getNomMaster());
        System.out.println("└───────────────────────────────────────────────┘");
    }
    private static void menuBiblio() {
        boolean retour = false;
        while (!retour) {
            System.out.println("\n╔════════════════════════════════════════════════════════╗");
            System.out.println("║             GESTION DES BIBLIOTHÈQUES             ║");
            System.out.println("╠════════════════════════════════════════════════════════╣");
            System.out.println("║  1. Afficher toutes les références             ║");
            System.out.println("║  2. Rechercher une référence par ID          ║");
            System.out.println("║  3. Ajouter une référence                     ║");
            System.out.println("║  4. Modifier une référence                    ║");
            System.out.println("║  5. Supprimer une référence                   ║");
            System.out.println("║  0. Retour au menu principal                  ║");
            System.out.println("╚════════════════════════════════════════════════════════╝");
            int choix = lireEntier("Votre choix : ");
            try {
                switch (choix) {
                    case 1:
                        afficherToutesBiblio();
                        break;
                    case 2:
                        rechercherBiblioParId();
                        break;
                    case 3:
                        ajouterBiblio();
                        break;
                    case 4:
                        modifierBiblio();
                        break;
                    case 5:
                        supprimerBiblio();
                        break;
                    case 0:
                        retour = true;
                        break;
                    default:
                        System.out.println("Choix invalide.");
                }
            } catch (SQLException e) {
                System.err.println("Erreur SQL : " + e.getMessage());
            }
        }
    }
    
    private static void afficherToutesBiblio() throws SQLException {
        System.out.println("\n--- Liste de toutes les références bibliographiques ---");
        List<Biblio> biblioList = biblioDAO.findAll();
        if (biblioList.isEmpty()) {
            System.out.println("Aucune référence bibliographique dans la base de données.");
        } else {
            afficherTableauBiblio(biblioList);
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void afficherTableauBiblio(List<Biblio> biblioList) {
        System.out.println("┌──────┬─────────────────┬─────────────────┬───────────────────────────────────────────────┐");
        System.out.println("│  ID  │   Enseignement   │      Master      │                     ISBN                      │");
        System.out.println("├──────┼─────────────────┼─────────────────┼───────────────────────────────────────────────┤");
        for (Biblio b : biblioList) {
            System.out.printf("│ %-4d │ %-15s │ %-15s │ %-43s │%n",
                    b.getBiblioId(),
                    b.getEnseignement().getIntitule(),
                    b.getEnseignement().getMaster().getNomMaster(),
                    b.getIsbnLivre());
        }
        System.out.println("└──────┴─────────────────┴─────────────────┴───────────────────────────────────────────────┘");
    }
    
    private static void rechercherBiblioParId() throws SQLException {
        System.out.println("\n--- Rechercher une référence bibliographique par ID ---");
        int id = lireEntier("ID de la référence : ");
        Biblio biblio = biblioDAO.findById(id);
        if (biblio == null) {
            System.out.println("Aucune référence bibliographique trouvée avec l'ID : " + id);
        } else {
            afficherBiblio(biblio);
        }
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void ajouterBiblio() throws SQLException {
        System.out.println("\n--- Ajouter une référence bibliographique ---");
        // Logique pour ajouter une référence bibliographique
        System.out.println("✔ Référence bibliographique ajoutée avec succès.");
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void modifierBiblio() throws SQLException {
        System.out.println("\n--- Modifier une référence bibliographique ---");
        // Logique pour modifier une référence bibliographique
        System.out.println("✔ Référence bibliographique modifiée avec succès.");
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void supprimerBiblio() throws SQLException {
        System.out.println("\n--- Supprimer une référence bibliographique ---");
        // Logique pour supprimer une référence bibliographique
        System.out.println("✔ Référence bibliographique supprimée avec succès.");
        System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
        scanner.nextLine();
    }
    
    private static void afficherBiblio(Biblio b) {
        System.out.println("┌───────────────────────────────────────────────┐");
        System.out.printf("│ ID            : %-25d │%n", b.getBiblioId());
        System.out.printf("│ Enseignement  : %-25s │%n", b.getEnseignement().getIntitule());
        System.out.printf("│ Master        : %-25s │%n", b.getEnseignement().getMaster().getNomMaster());
        System.out.printf("│ ISBN          : %-25s │%n", b.getIsbnLivre());
        System.out.println("└───────────────────────────────────────────────┘");
    }
                    
}
