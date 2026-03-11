package tn.esprit.spring.b2u_hub.controller;


import tn.esprit.spring.b2u_hub.entity.Equipe;
import tn.esprit.spring.b2u_hub.serviceinterface.IEquipeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/equipe")
@RequiredArgsConstructor
public class EquipeController {
    private final IEquipeService equipeService;

    // ajouter equipe
    @PostMapping("/add")
    public Equipe ajouterEquipe(@RequestBody Equipe equipe){
        return equipeService.ajouterEquipe(equipe);
    }

    // afficher toutes les equipes
    @GetMapping("/all")
    public List<Equipe> getAllEquipes(){
        return equipeService.getAllEquipes();
    }

    // afficher equipe par id
    @GetMapping("/{id}")
    public Equipe getEquipeById(@PathVariable String id){
        return equipeService.getEquipeById(id);
    }

    // modifier equipe
    @PutMapping("/update")
    public Equipe modifierEquipe(@RequestBody Equipe equipe){
        return equipeService.modifierEquipe(equipe);
    }

    // supprimer equipe
    @DeleteMapping("/delete/{id}")
    public void supprimerEquipe(@PathVariable String id){
        equipeService.supprimerEquipe(id);
    }
}
