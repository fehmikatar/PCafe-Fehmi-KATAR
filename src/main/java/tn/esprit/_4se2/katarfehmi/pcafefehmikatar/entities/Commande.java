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
@Table(name = "Commande")
@Entity (name = "Commande")
public class Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="idCommande")
    private Long idCommande;
    @Column (name ="TotalCommande")
    private float TotalCommande;
    @Temporal(TemporalType.DATE)
    private Date dateCommande;
    @Enumerated(EnumType.STRING)
    StatusCommande statusCommande;
    @ManyToOne
    private Client client;
    @OneToMany(mappedBy = "commande")
    List<Detail_Commande> detail_commande;
}