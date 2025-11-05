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
@Table(name = "Promotion")
@Entity (name = "Promotion")
public class Promotion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="idPromotion")
    private Long idPromotion;
    @Column (name ="PourcentagePromo")
    private String PourcentagePromo;
    @Temporal(TemporalType.DATE)
    private Date dateDebutPromo;
    @Temporal(TemporalType.DATE)
    private Date dateFinPromo;
    @ManyToMany(mappedBy="promotion")
    List<Article> articles;
}