package tn.esprit.spring.b2u_hub.entity;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "enterprises")
public class Entreprise {

    @Id
    private String id;

    @NotBlank(message = "Name is required")
    private String name;
    private String description;
    private String sector;          // secteur d'activité
    private String address;

    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid (contain @ and .)")
    private String email;

    @NotBlank(message = "Phone is required")
    @Pattern(regexp = "^[0-9]{8}$", message = "Phone must contain exactly 8 digits")
    private String phone;
}
