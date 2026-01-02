package de.svi.partner.service;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import de.svi.partner.domain.PartnerDto;
import jakarta.inject.Singleton;

@Singleton
public class PartnerInMemoryPersistenceService implements PartnerRepositoryService {
  
  private static final Logger log = LoggerFactory.getLogger(PartnerInMemoryPersistenceService.class);
  
  private static long idCount = 1;
  
  private static long incrementId() {
    return idCount++;
  }
  
  private static Map<Long, PartnerDto> partnerMap = new ConcurrentHashMap<>();
  static {
    var partner = new PartnerDto();
    partner.description = "test partner";
    partner.name = "Mustermann";
    partner.vorname = "Test";
    partner.geburtsDatum = Date.valueOf("1991-11-11");
    partner.strasse = "Musterstr";
    partner.hausNummer = 23;
    partner.plz = 123444;
    partner.land = "DE";
    partner.setId(incrementId());
    
    partnerMap.put(partner.getId(), partner);
    
    partner = new PartnerDto();
    partner.description = "test partner2";
    partner.name = "Musterfrau";
    partner.vorname = "Max";
    partner.geburtsDatum = Date.valueOf("1991-11-11");
    partner.strasse = "Musterstr2";
    partner.hausNummer = 45;
    partner.plz = 345666;
    partner.land = "DE";
    partner.setId(incrementId());
    
    partnerMap.put(partner.getId(), partner);
  }
  
  public PartnerDto persistOrUpdate(PartnerDto partner) {
    log.debug("Request to save Partner : {}", partner);
    if (partner.getId() != null) {
      if (!partnerMap.containsKey(partner.getId())) {
        throw new RuntimeException("no partner with id: " + partner.getId());
      }
      partnerMap.replace(partner.getId(), partner);
    } else {
      partner.setId(incrementId());
      partnerMap.put(partner.getId(), partner);
    }
    return partner;
  }
  
  /**
   * Delete the Partner by id.
   *
   * @param id the id of the entity.
   */
  public PartnerDto delete(Long id) {
    log.debug("Request to delete Partner : {}", id);
    PartnerDto deleted = partnerMap.get(id);
    partnerMap.remove(id);
    return deleted;
  }
  
  /**
   * Get one Partner by id.
   *
   * @param id the id of the entity.
   * @return the entity.
   */
  public Optional<PartnerDto> findOne(Long id) {
    log.debug("Request to get Partner : {}", id);
    if (partnerMap.containsKey(id)) {
      return Optional.of(partnerMap.get(id));
    }
    return Optional.empty();
  }
  
  /**
   * Get all the partners.
   * 
   * @param page the pagination information.
   * @return the list of entities.
   */
  public List<PartnerDto> findAll() {
    log.debug("Request to get all Partners");
    return new ArrayList<>(partnerMap.values());
  }
  
}
