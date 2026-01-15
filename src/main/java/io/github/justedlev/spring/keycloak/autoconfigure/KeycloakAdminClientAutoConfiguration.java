package io.github.justedlev.spring.keycloak.autoconfigure;

import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.KeycloakBuilder;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
@EnableConfigurationProperties(KeycloakAdminClientConfigurationProperties.class)
@ConditionalOnClass(Keycloak.class)
@ConditionalOnProperty(name = "keycloak.config.admin.client.enabled", matchIfMissing = true)
public class KeycloakAdminClientAutoConfiguration {
    @Bean
    @ConditionalOnMissingBean
    Keycloak keycloak(KeycloakAdminClientConfigurationProperties properties) {
        return KeycloakBuilder.builder()
                .serverUrl(properties.getServerUrl())
                .realm(properties.getRealm())
                .username(properties.getUsername())
                .password(properties.getPassword())
                .clientId(properties.getClientId())
                .clientSecret(properties.getClientSecret())
                .grantType(properties.getGrantType())
                .scope(properties.getScope())
                .build();
    }
}
