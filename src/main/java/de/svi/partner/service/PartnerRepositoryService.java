package de.svi.partner.service;

import java.util.List;
import java.util.Optional;

import de.svi.partner.domain.PartnerDto;

public interface PartnerRepositoryService {
  
  public PartnerDto persistOrUpdate(PartnerDto partner);
  
  /**
   * Delete the Partner by id.
   *
   * @param id the id of the entity.
   */
  public PartnerDto delete(Long id);
  
  /**
   * Get one Partner by id.
   *
   * @param id the id of the entity.
   * @return the entity.
   */
  public Optional<PartnerDto> findOne(Long id);
  /**
   * Get all the partners.
   * 
   * @param page the pagination information.
   * @return the list of entities.
   */
  public List<PartnerDto> findAll();
  
}
