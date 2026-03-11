package tn.esprit.spring.b2u_hub.service;

import tn.esprit.spring.b2u_hub.entity.Entreprise;

import java.util.List;
import java.util.Optional;

public interface IEntrepriseService {

    List<Entreprise> getAllEnterprises();
    Optional<Entreprise> getEnterpriseById(String id);
    Entreprise createEnterprise(Entreprise enterprise);
    Entreprise updateEnterprise(String id, Entreprise enterprise);
    void deleteEnterprise(String id);
}
