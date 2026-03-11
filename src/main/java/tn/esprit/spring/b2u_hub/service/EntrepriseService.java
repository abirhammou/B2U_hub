package tn.esprit.spring.b2u_hub.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.b2u_hub.entity.Entreprise;
import tn.esprit.spring.b2u_hub.repository.EntrepriseRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EntrepriseService implements IEntrepriseService{

    private final EntrepriseRepository enterpriseRepository;

    @Override
    public List<Entreprise> getAllEnterprises() {
        return enterpriseRepository.findAll();
    }

    @Override
    public Optional<Entreprise> getEnterpriseById(String id) {
        return enterpriseRepository.findById(id);
    }

    @Override
    public Entreprise createEnterprise(Entreprise enterprise) {
        return enterpriseRepository.save(enterprise);
    }

    @Override
    public Entreprise updateEnterprise(String id, Entreprise enterprise) {
        return enterpriseRepository.findById(id)
                .map(existing -> {
                    existing.setName(enterprise.getName());
                    existing.setDescription(enterprise.getDescription());
                    existing.setSector(enterprise.getSector());
                    existing.setAddress(enterprise.getAddress());
                    existing.setEmail(enterprise.getEmail());
                    existing.setPhone(enterprise.getPhone());
                    return enterpriseRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Enterprise not found with id: " + id));
    }

    @Override
    public void deleteEnterprise(String id) {
        enterpriseRepository.deleteById(id);
    }
}
