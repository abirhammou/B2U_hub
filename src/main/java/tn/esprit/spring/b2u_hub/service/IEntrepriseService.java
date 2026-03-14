package tn.esprit.spring.b2u_hub.service;

import tn.esprit.spring.b2u_hub.DTO.EntrepriseDTO;
import tn.esprit.spring.b2u_hub.entity.Entreprise;

import java.util.List;
import java.util.Optional;

public interface IEntrepriseService {

    List<Entreprise> getAllEnterprises();

    Optional<Entreprise> getEnterpriseById(String id);

    void createEnterprise(EntrepriseDTO dto);

    Entreprise updateEnterprise(String id, EntrepriseDTO dto);

    void deleteEnterprise(String id);
}
