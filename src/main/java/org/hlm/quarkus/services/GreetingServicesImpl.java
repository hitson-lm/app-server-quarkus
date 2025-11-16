package org.hlm.quarkus.services;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.hlm.quarkus.config.ApplicationProperties;
import org.hlm.quarkus.config.ConfigHeadersProperties;
import org.hlm.quarkus.model.Person;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ApplicationScoped
public class GreetingServicesImpl {

  @Inject
  private ConfigHeadersProperties configHeadersProperties;

  @Inject
  private ApplicationProperties applicationProperties;

  private static final Logger log = LoggerFactory.getLogger(GreetingServicesImpl.class);

  public Person getPerson() {

    Person response = new Person("Hitson", "Lapa", "30");

    log.info("Headers Properties: " + configHeadersProperties.headerCommon());

    log.info("Properties Autorization: " + applicationProperties.getAuthorization());
    log.info("Properties Susbcription: " + applicationProperties.getSusbcription());

    return response;
  }
}
