package tn.esprit._4se2.katarfehmi.pcafefehmikatar.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Builder
@Getter
@Setter
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "Article")
@Entity(name = "Article")
public class Article{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="idArticle")
    private Long idArticle;

    @Column (name ="nomArticle")
    private String nomArticle;
    @Column(name ="prixArticle")
    private float prixArticle;
    @Enumerated(EnumType.STRING)
    TypeArticle typeArticle;
    @OneToMany(mappedBy = "article")
    List<Detail_Commande> de_commande;
    @ManyToMany
    List<Promotion> promotion;


}