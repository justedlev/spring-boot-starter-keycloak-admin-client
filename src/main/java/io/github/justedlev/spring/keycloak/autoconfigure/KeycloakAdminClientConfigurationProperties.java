package io.github.justedlev.spring.keycloak.autoconfigure;

import lombok.Getter;
import lombok.Setter;
import org.keycloak.admin.client.Config;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Setter
@Getter
@ConfigurationProperties(prefix = "keycloak.config.admin.client")
public class KeycloakAdminClientConfigurationProperties extends Config {
    private boolean enabled = true;

    public KeycloakAdminClientConfigurationProperties() {
        super(null, null, null, null, null, null);
    }
}
