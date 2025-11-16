package org.hlm.quarkus.config;

import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.config.inject.ConfigProperty;

@ApplicationScoped
public class ApplicationProperties {

  @ConfigProperty(name = "quarkus.header-common.Authorization")
  private String authorization;

  @ConfigProperty(name = "quarkus.header-business.susbcription")
  private String susbcription;


  public String getSusbcription() {
    return susbcription;
  }

  public String getAuthorization() {
    return this.authorization;
  }
}
