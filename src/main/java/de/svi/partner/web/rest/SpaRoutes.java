package de.svi.partner.web.rest;

import java.util.logging.Logger;

import io.quarkus.runtime.Startup;
import io.quarkus.vertx.web.Route;
import io.vertx.ext.web.RoutingContext;

@Startup
public class SpaRoutes {
  
  static Logger logger = Logger.getLogger(SpaRoutes.class.getName());
  
  public SpaRoutes() {
    logger.info("initialized");
  }
  
  String base = System.getenv().getOrDefault("BASE", "/isi-partner-ui/");
  
  @Route(regex = "^(\\/*/about|\\/*/partner-edit|\\/*/partner-details|\\/*/partner-list)$", methods = Route.HttpMethod.GET)
  void spa(RoutingContext rc) {
    logger.info("redirekt to: " + base);
    rc.reroute(base);
  }
}