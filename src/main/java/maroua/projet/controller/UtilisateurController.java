package maroua.projet.controller;

import maroua.projet.Exception.UtilisateurException;
import maroua.projet.dto.RequestUtilisateur;
import maroua.projet.dto.ResponseUtilisateur;
import maroua.projet.entity.Utilisateur;
import maroua.projet.service.UtilisateurService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping(path = "utilisateur")
public class UtilisateurController {

    private final UtilisateurService utilisateurService;

    public UtilisateurController(UtilisateurService utilisateurService) {
        this.utilisateurService = utilisateurService;
    }

    @PostMapping()
    public ResponseUtilisateur ajouter (@RequestBody RequestUtilisateur requestUtilisateur) throws UtilisateurException {
        return utilisateurService.ajouter(requestUtilisateur);
    }

    @GetMapping
    public List<Utilisateur> AfficherUtilisateur () {
        return utilisateurService.AfficherUtilisateur();
    }

    @DeleteMapping(path = "{id}")
    public void supprimer (@PathVariable Integer id){
        utilisateurService.SupprimerUtilisateur(id);
    }

    @PutMapping
    public ResponseUtilisateur ModifierUtilisateur (@RequestBody RequestUtilisateur requestUtilisateur) throws UtilisateurException {
        return utilisateurService.modifierUtilisateur(requestUtilisateur);
    }

    @GetMapping("/showDateNaissance")
    public LocalDateTime AfficherDateDeNaissance (@RequestBody RequestUtilisateur requestUtilisateur) throws UtilisateurException {
        return utilisateurService.AfficherDateDeNaissance(requestUtilisateur);
    }

    @GetMapping("/UtilisateurEnVie")
    public List<Utilisateur> afficherUtilisateursEnVie() {
        return utilisateurService.AfficherUtilisateurEnVie();
    }

    @GetMapping("/deuxiemeLettre-a")
    public List<Utilisateur> afficherUtilisateursDeuxiemeLettreNomA() {
        return utilisateurService.getUtilisateursAvecDeuxiemeLettreNomA();
    }

    @GetMapping("/recherche/{nomOrPrenom}")
    public List<ResponseUtilisateur> rechercherParNomOuPrenom(@PathVariable String nomOrPrenom) {
        return utilisateurService.chercherNomOrPrenom(nomOrPrenom);
    }
}
