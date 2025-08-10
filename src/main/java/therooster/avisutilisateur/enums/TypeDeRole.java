package therooster.avisutilisateur.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static therooster.avisutilisateur.enums.TypePermission.*;

@Getter
@AllArgsConstructor
public enum TypeDeRole {
    UTILISATEUR(
            Set.of(UTILISATEUR_CREATE_AVIS)
    ),

    MANAGER(
            Set.of(

                    MANAGER_CREATE,
                    MANAGER_UPDATE,
                    MANAGER_READ,
                    MANAGER_DELETE_AVIS
            )
    ),

    ADMINISTRATEUR(
            Set.of(
                    ADMINISTRATEUR_CREATE,
                    ADMINISTRATEUR_UPDATE,
                    ADMINISTRATEUR_DELETE,
                    ADMINISTRATEUR_READ,

                    MANAGER_CREATE,
                    MANAGER_UPDATE,
                    MANAGER_READ,
                    MANAGER_DELETE_AVIS
            )
    );


    private final Set<TypePermission> permissions;

    public Collection<? extends GrantedAuthority> getAuthorities() {
        List<SimpleGrantedAuthority> authorities = this.getPermissions().stream().map(
                permission -> new SimpleGrantedAuthority(permission.getLibelle())
        ).collect(Collectors.toList());

        authorities.add(new SimpleGrantedAuthority("ROLE_" + this.name()));
        return authorities;

    }
}
