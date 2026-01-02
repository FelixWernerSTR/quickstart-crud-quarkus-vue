package de.svi.partner.web.rest;

import java.util.List;
import java.util.Optional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import de.svi.partner.domain.PartnerDto;
import de.svi.partner.service.PartnerRepositoryService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.NotAllowedException;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

/**
 * REST controller for managing {@link de.svi.partner.domain.PartnerDto}.
 */
@Path("/api/partners")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@ApplicationScoped
public class PartnerResource {
  
  private static final Logger logger = LogManager.getLogger(PartnerResource.class);
  
  private PartnerRepositoryService partnerService;
  
  @Inject
  public PartnerResource(PartnerRepositoryService partnerService) {
    this.partnerService = partnerService;
  }
  
  /**
   * {@code POST  /partners} : Create a new partner.
   */
  @POST
  public Response createPartner(PartnerDto partner, @Context UriInfo uriInfo) {
    logger.debug("REST request to save Partner : {}", partner);
    if (partner.getId() != null) {
      throw new NotFoundException("A new partner cannot already have an ID");
    }
    var result = partnerService.persistOrUpdate(partner);
    return Response.ok(result).build();
  }
  
  /**
   * {@code PUT  /partners} : Updates an existing partner.
   */
  @PUT
  @Path("/{id}")
  public Response updatePartner(PartnerDto partner, @PathParam("id") Long id) {
    logger.debug("REST request to update Partner : {}", partner);
    if (partner.getId() == null) {
      throw new NotAllowedException("Invalid id");
    }
    var result = partnerService.persistOrUpdate(partner);
    var response = Response.ok().entity(result);
    return response.build();
  }
  
  /**
   * {@code DELETE  /partners/:id} : delete the "id" partner.
   *
   * @param id the id of the partner to delete.
   * @return the {@link Response} with status {@code 204 (NO_CONTENT)}.
   */
  @DELETE
  @Path("/{id}")
  public Response deletePartner(@PathParam("id") Long id) {
    logger.debug("REST request to delete Partner : {}", id);
    partnerService.delete(id);
    var response = Response.noContent();
    return response.build();
  }
  
  /**
   * {@code GET  /partners} : get all the partners.
   *
   * @param pageRequest the pagination information.
   * @return the {@link Response} with status {@code 200 (OK)} and the list of partners in body.
   */
  @GET
  public Response getAllPartners(@Context UriInfo uriInfo) {
    logger.info("REST request to get a page of Partners");
    
    List<PartnerDto> result = partnerService.findAll();
    var response = Response.ok().entity(result);
    
    return response.build();
  }
  
  /**
   * {@code GET  /partners/:id} : get the "id" partner.
   *
   * @param id the id of the partner to retrieve.
   * @return the {@link Response} with status {@code 200 (OK)} and with body the partner, or with status {@code 404 (Not Found)}.
   */
  @GET
  @Path("/{id}")
  public Response getPartner(@PathParam("id") Long id) {
    logger.debug("REST request to get Partner : {}", id);
    Optional<PartnerDto> partner = partnerService.findOne(id);
    var response = Response.ok().entity(partner);
    return response.build();
  }
  
  @POST
  @Path("/log/{severity}")
  @Consumes(MediaType.TEXT_PLAIN)
  public void log(String message, @PathParam("severity") String severity) {
    logger.debug("/api/partners/* wird aus ui protokolliert");
    switch (severity) {
      case "warn":
        logger.warn(message);
        break;
      case "error":
        logger.error(message);
        break;
      default:
        logger.info(message);
        break;
    }
  }
}
