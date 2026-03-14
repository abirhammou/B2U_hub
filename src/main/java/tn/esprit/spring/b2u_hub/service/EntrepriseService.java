package tn.esprit.spring.b2u_hub.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.b2u_hub.DTO.EntrepriseDTO;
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
    public void createEnterprise(EntrepriseDTO dto) {

        Entreprise enterprise = new Entreprise();

        enterprise.setName(dto.getName());
        enterprise.setDescription(dto.getDescription());
        enterprise.setSector(dto.getSector());
        enterprise.setAddress(dto.getAddress());
        enterprise.setEmail(dto.getEmail());
        enterprise.setPhone(dto.getPhone());

        enterpriseRepository.save(enterprise);
    }
    @Override
    public Entreprise updateEnterprise(String id, EntrepriseDTO dto) {

        return enterpriseRepository.findById(id)
                .map(existing -> {

                    existing.setName(dto.getName());
                    existing.setDescription(dto.getDescription());
                    existing.setSector(dto.getSector());
                    existing.setAddress(dto.getAddress());
                    existing.setEmail(dto.getEmail());
                    existing.setPhone(dto.getPhone());

                    return enterpriseRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Enterprise not found with id: " + id));
    }

    @Override
    public void deleteEnterprise(String id) {
        enterpriseRepository.deleteById(id);
    }
}
