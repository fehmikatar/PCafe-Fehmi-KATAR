package tn.esprit._4se2.katarfehmi.pcafefehmikatar.entities;


import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity (name = "adresse")
@Builder
@Getter
@Setter
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "Adresse")
public class Adresse {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
     private Long id;
    @Column (name ="rue" )
     private String rue;
    @Column(name ="ville")
     private String ville;
    @Column (name = "codePostal")
     private long codePostal;
}