package tn.esprit.spring.b2u_hub.seviceimpl;
import tn.esprit.spring.b2u_hub.entity.Equipe;
import tn.esprit.spring.b2u_hub.repository.Equiperepository;
import tn.esprit.spring.b2u_hub.serviceinterface.IEquipeService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class Equipeserviceimpl implements IEquipeService {
    private final Equiperepository equiperepository;
    public Equipeserviceimpl(Equiperepository equiperepository) {
        this.equiperepository = equiperepository;
    }

    @Override
    public Equipe ajouterEquipe(Equipe equipe) {
        return equiperepository.save(equipe);
    }

    @Override
    public List<Equipe> getAllEquipes() {
        return equiperepository.findAll();
    }



    @Override
    public Equipe getEquipeById(String id) {
        return equiperepository.findById(id).orElse(null);
    }

    @Override
    public Equipe modifierEquipe(Equipe equipe) {
        return equiperepository.save(equipe);
    }

    @Override
    public void supprimerEquipe(String id) {
        equiperepository.deleteById(id);
    }

}
