package com.automation.config;

import org.aeonbits.owner.Config;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
    "system:properties",
    "system:env",
    "file:${user.dir}/src/test/resources/config/config.properties" })
public interface FrameworkConfig extends Config {

  @Key("baseURL")
  String base_url();

  @DefaultValue("https://reqres.in")
  String base_uri();

  @Key("timeout")
  @DefaultValue("5000")
  int timeout();

  @Key("environment")
  @DefaultValue("qa")
  String environment();

  @DefaultValue("5")
  int retry_count();

  @DefaultValue("false")
  boolean retry_failed_tests();

  @DefaultValue("yes")
  String override_reports();
}
