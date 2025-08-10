package therooster.avisutilisateur.enums;

import lombok.Getter;

@Getter
public enum TypePermission {

    ADMINISTRATEUR_CREATE,
    ADMINISTRATEUR_UPDATE,
    ADMINISTRATEUR_DELETE,
    ADMINISTRATEUR_READ,


    MANAGER_CREATE,
    MANAGER_UPDATE,
    MANAGER_READ,
    MANAGER_DELETE_AVIS,


    UTILISATEUR_CREATE_AVIS;


    private final String libelle;


    TypePermission() {
        this.libelle = this.name();
    }
}

