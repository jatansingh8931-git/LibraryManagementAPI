package LibraryManagementAPI.AuthenticationAndAuthorization;

import LibraryManagementAPI.Entity.AuthenticationEntity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public class WrapperForDatabase implements UserDetails {
    private AuthenticationEntity authenticationEntity;
    public WrapperForDatabase(AuthenticationEntity authenticationEntity){
        this.authenticationEntity = authenticationEntity;
    }
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(authenticationEntity.getRole()));
    }

    @Override
    public String getPassword() {
        return authenticationEntity.getPassword();
    }

    @Override
    public String getUsername() {
        return authenticationEntity.getUsername();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
