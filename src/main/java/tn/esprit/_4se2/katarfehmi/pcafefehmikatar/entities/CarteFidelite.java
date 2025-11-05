package tn.esprit._4se2.katarfehmi.pcafefehmikatar.entities;


import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.Date;

@Builder
@Getter
@Setter
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "CarteFidelite")
@Entity (name = "CarteFidelite")
public class CarteFidelite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="idCarteFidelite")
    private Long idClientCarteFidelite;

    @Column (name ="PointsAccumules")
    private String PointsAccumules;


    @Temporal(TemporalType.DATE)
    private Date dateCreation;

    @OneToOne
    Client client;
}