package tn.esprit.spring.b2u_hub.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.spring.b2u_hub.entity.Entreprise;

@Repository
public interface EntrepriseRepository extends MongoRepository<Entreprise, String> {

}
