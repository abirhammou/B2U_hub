package tn.esprit.spring.b2u_hub.repository;
import org.springframework.data.mongodb.repository.MongoRepository;
import tn.esprit.spring.b2u_hub.entity.Equipe;
import org.springframework.stereotype.Repository;

@Repository
public interface Equiperepository extends MongoRepository<Equipe, String> {

}
