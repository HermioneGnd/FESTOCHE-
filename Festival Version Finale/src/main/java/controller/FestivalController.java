package controller;

import dao.ArtisteDAO;
import dao.ClientDAO;
import models.Client;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


import dao.FestivalDAO;
import models.Concert;
import java.util.List;
import org.springframework.ui.Model;

import jakarta.servlet.http.HttpSession;
import java.sql.Date;
import java.util.UUID;

@Controller
public class FestivalController {

    private final ClientDAO clientDAO = new ClientDAO();
    private final ArtisteDAO artisteDAO = new ArtisteDAO();
    private final FestivalDAO festivalDAO = new FestivalDAO();

    @GetMapping("/")
    public String index(Model model) {
        // 💡 On récupère la liste via TA méthode existante
        List<Concert> listeConcerts = festivalDAO.getProgrammationWeb();
        
        // On l'envoie au HTML sous le nom "concerts"
        model.addAttribute("concerts", listeConcerts);
        
        return "index";
    }

    @PostMapping("/login")
    public String login(@RequestParam String mail, 
                        @RequestParam String mot_de_passe, 
                        HttpSession session) {
        
        String idArtiste = artisteDAO.connecterArtiste(mail, mot_de_passe);
        if (idArtiste != null) {
            session.setAttribute("role", "ADMIN");
            session.setAttribute("idArtiste", idArtiste);
            session.setAttribute("userMail", mail);
            return "redirect:/"; 
        }
        
        Client client = clientDAO.connecterClient(mail, mot_de_passe);
        if (client != null) {
            session.setAttribute("user", client);
            session.setAttribute("role", "CLIENT");
            return "redirect:/";
        } 
        
        return "redirect:/?error=wrong_credentials";
    }

    @PostMapping("/register")
    public String register(@RequestParam String nom,
                           @RequestParam String prenom,
                           @RequestParam String mail,
                           @RequestParam String mot_de_passe,
                           @RequestParam(defaultValue = "CLIENT") String typeCompte, 
                           @RequestParam(required = false) String date_naissance,
                           @RequestParam(required = false) String nom_de_scene,
                           @RequestParam(required = false) String numero_tel,
                           @RequestParam(required = false) String adresse,
                           @RequestParam(required = false) String insta,
                           HttpSession session) {
        
        String idUnique = UUID.randomUUID().toString().substring(0, 10);
        boolean succes = false;

        if ("ARTISTE".equals(typeCompte)) {
            String nomScene = (nom_de_scene != null && !nom_de_scene.isBlank()) ? nom_de_scene : nom;
            succes = artisteDAO.inscrireArtiste(idUnique, nom, prenom, nomScene, numero_tel, mail, insta, mot_de_passe);
            if (succes) {
                session.setAttribute("role", "ADMIN");
                session.setAttribute("idArtiste", idUnique);
                session.setAttribute("userMail", mail);
                return "redirect:/";
            }
        } else {
            String statutBilletParDefaut = "No"; 
            Date dateValide = (date_naissance != null && !date_naissance.isBlank()) ? Date.valueOf(date_naissance) : new Date(System.currentTimeMillis());

            Client nouveauClient = new Client(
                idUnique, nom, prenom, dateValide,
                statutBilletParDefaut, numero_tel, adresse, mot_de_passe, mail
            );

            succes = clientDAO.inscrireClient(nouveauClient);
            if (succes) {
                session.setAttribute("user", nouveauClient);
                session.setAttribute("role", "CLIENT");
                return "redirect:/";
            }
        }

        return "redirect:/?error=registration_failed";
    }

    // 💡 LA ROUTE QUI MANQUAIT PROBABLEMENT :
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        System.out.println("🔌 Déconnexion de l'utilisateur...");
        session.invalidate(); 
        return "redirect:/"; 
    }

    @PostMapping("/concert/add")
    public String ajouterConcert(@RequestParam String nomScene, @RequestParam int idScene, @RequestParam String horaire) {
        festivalDAO.ajouterConcert(nomScene, idScene, horaire);
        return "redirect:/"; // Recharge la page d'accueil
    }

    @PostMapping("/concert/delete")
    public String supprimerConcert(@RequestParam String nomScene, @RequestParam int idScene, @RequestParam String horaire) {
        festivalDAO.supprimerConcert(nomScene, idScene, horaire);
        return "redirect:/";
    }

    @PostMapping("/setlist/add")
    public String ajouterMusique(@RequestParam String nomScene, @RequestParam String titre) {
        festivalDAO.ajouterMusiqueSetlist(nomScene, titre);
        return "redirect:/";
    }

    @GetMapping("/billetterie")
    public String afficherBilletterie(HttpSession session, Model model) {
        // Si l'utilisateur n'est pas connecté, on le redirige vers l'accueil (qui affiche le pop-up)
        if (session.getAttribute("role") == null) {
            return "redirect:/";
        }
        
        // On envoie la liste des billets au modèle Thymeleaf
        model.addAttribute("billets", festivalDAO.getBillets());
        return "billetterie";
    }

    @PostMapping("/billetterie/acheter")
    public String acheterBillet(@RequestParam String typeBillet, HttpSession session) {
        String mailClient = (String) session.getAttribute("mail");
        
        if (mailClient != null) {
            // 1. Mise à jour en Base de données
            festivalDAO.acheterBillet(mailClient, typeBillet);
            
            // 2. Mise à jour de la session pour rafraîchir l'affichage immédiatement
            session.setAttribute("statut_billet", "Acheté (" + typeBillet + ")");
        }
        
        return "redirect:/billetterie";
    }
}