package tn.esprit.spring.b2u_hub.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.*;
import lombok.experimental.FieldDefaults;


@Document(collection = "equipes")

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Equipe {

    @Id
    String idEquipe;

    String nomMembresEquipe;

    String descriptionProfil;





   // @JsonIgnore
   // @OneToMany(mappedBy = "equipe", cascade = CascadeType.ALL)
    //List<Etudiant> etudiants;



   // @JsonIgnore
   // @OneToOne(mappedBy = "equipeAssocie")
   // Projet projet;
}