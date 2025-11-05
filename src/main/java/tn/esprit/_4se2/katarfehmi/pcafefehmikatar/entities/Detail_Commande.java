package tn.esprit._4se2.katarfehmi.pcafefehmikatar.entities;


import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Builder
@Getter
@Setter
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "Detailcommande")
@Entity(name = "Detailcommande")
public class Detail_Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="idDetailCommande")
    private Long idDetailCommande;

    @Column (name ="QuantiteArticle")
    private int QuantiteArticle;
    @Column (name ="SousTotalDetailArticle")
    private float SousTotalDetailArticle;
    @Column (name ="SousTotalDetailArticlePresPromo")
    private float SousTotalDetailArticlePresPromo;
    @ManyToOne
    Commande commande;
    @ManyToOne
    Article article;


}