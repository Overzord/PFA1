package Login.authentification.authentification.Payload.response;

import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;
import java.util.List;

public class JwtResponse {
    private String token;
    private String type="Bearer";
    private Long id;
    private String username;
    private Collection<?extends GrantedAuthority> authorities;

    public JwtResponse(String accessToken, Long id, String username, String email, List<String> roles){
        this.token=accessToken;
        this.id=id;
        this.username=username;
        this.authorities=authorities;
    }

    public JwtResponse(String jwt, String username, Collection<? extends GrantedAuthority> authorities) {
    }

    public String getAccessToken() {
        return token;
    }

    public void setAccessToken(String accessToken) {
        this.token = accessToken;
    }

    public String getTokenType() {
        return type;
    }

    public void setTokenType(String tokenType) {
        this.type = tokenType;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    public void setAuthorities(Collection<? extends GrantedAuthority> authorities) {
        this.authorities = authorities;
    }
}

