package tn.esprit.spring.b2u_hub.serviceinterface;
import tn.esprit.spring.b2u_hub.entity.Equipe;

import java.util.List;

public interface IEquipeService {
    Equipe ajouterEquipe(Equipe equipe);

    List<Equipe> getAllEquipes();

    Equipe getEquipeById(String id);

    Equipe modifierEquipe(Equipe equipe);

    void supprimerEquipe(String id);
}
