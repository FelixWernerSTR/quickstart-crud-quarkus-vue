package de.svi.partner.domain;

import java.io.Serializable;
import java.util.Date;

import jakarta.json.bind.annotation.JsonbDateFormat;

public class PartnerDto implements Serializable {
  
  private static final long serialVersionUID = 1L;
  
  public Long id;
  
  public String description;
  
  public String name;
  
  public String vorname;
  
  @JsonbDateFormat(JsonbDateFormat.TIME_IN_MILLIS)
  public Date geburtsDatum;
  
  public String strasse;
  
  public Integer hausNummer;
  
  public Integer plz;
  
  public String land;
  
  public Long getId() {
    return id;
  }
  
  public void setId(Long id) {
    this.id = id;
  }
  
  public String getDescription() {
    return description;
  }
  
  public void setDescription(String description) {
    this.description = description;
  }
  
  public String getName() {
    return name;
  }
  
  public void setName(String name) {
    this.name = name;
  }
  
  public String getVorname() {
    return vorname;
  }
  
  public void setVorname(String vorname) {
    this.vorname = vorname;
  }
  
  public Date getGeburtsDatum() {
    return geburtsDatum;
  }
  
  public void setGeburtsDatum(Date geburtsDatum) {
    this.geburtsDatum = geburtsDatum;
  }
  
  public String getStrasse() {
    return strasse;
  }
  
  public void setStrasse(String strasse) {
    this.strasse = strasse;
  }
  
  public Integer getHausNummer() {
    return hausNummer;
  }
  
  public void setHausNummer(Integer hausNummer) {
    this.hausNummer = hausNummer;
  }
  
  public Integer getPlz() {
    return plz;
  }
  
  public void setPlz(Integer plz) {
    this.plz = plz;
  }
  
  public String getLand() {
    return land;
  }
  
  public void setLand(String land) {
    this.land = land;
  }
  
}
