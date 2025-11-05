package tn.esprit._4se2.katarfehmi.pcafefehmikatar.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class AdresseResponse {
    private Long id;
    private String rue;
    private String ville;
    private long codePostal;

}
