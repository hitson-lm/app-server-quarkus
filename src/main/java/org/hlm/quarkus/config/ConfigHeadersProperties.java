package org.hlm.quarkus.config;

import io.smallrye.config.ConfigMapping;

import java.util.Map;

@ConfigMapping(prefix = "quarkus")
public interface ConfigHeadersProperties {

  Map<String, String> headerCommon();
}
