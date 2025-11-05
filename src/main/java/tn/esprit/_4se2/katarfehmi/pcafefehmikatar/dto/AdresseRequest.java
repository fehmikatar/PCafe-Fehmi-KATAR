package tn.esprit._4se2.katarfehmi.pcafefehmikatar.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class AdresseRequest {
    private String rue;
    private String ville;
    private long codePostal;

}
