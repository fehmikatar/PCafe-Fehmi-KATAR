package tn.esprit._4se2.katarfehmi.pcafefehmikatar.mappers;

import org.mapstruct.Mapper;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.dto.AdresseRequest;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.dto.AdresseResponse;
import tn.esprit._4se2.katarfehmi.pcafefehmikatar.entities.Adresse;

@Mapper(componentModel = "spring")
public interface AdresseMapper {
    Adresse toEntity(AdresseRequest adresseRequest);
    AdresseResponse toDto(Adresse adresse);
}
