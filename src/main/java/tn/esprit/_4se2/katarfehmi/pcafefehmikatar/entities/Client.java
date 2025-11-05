package tn.esprit._4se2.katarfehmi.pcafefehmikatar.entities;


import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.Date;
import java.util.List;

@Builder
@Getter
@Setter
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "client")
@Entity(name = "client")

public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="idClient")
    private Long idClient;
    @Column (name ="nom")
    private String nom;
    @Column(name ="prenom")
    private String prenpm;
    @OneToOne
    Adresse adresse;
    @OneToOne
    CarteFidelite carteFid;
    @OneToMany(mappedBy = "client")
    List<Commande> commandes;
    @Temporal(TemporalType.DATE)
    private Date dateNaissance;
}