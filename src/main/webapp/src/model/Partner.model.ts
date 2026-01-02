export class PartnerDto {
  constructor(
	public id?: number | null,
    public name?: string | null,
    public vorname?: string | null,
    public geburtsDatum?: Date | null,
	public description?: string | null,
	public strasse?: string | null,
	public hausNummer?: number | null,
	public plz?: number | null,
	public land?: string | null,
	
  ) {}

  static empty() {
    return new PartnerDto();
  }
  
  public setId(s: number|null) {
    this.id = s;
    return this;
  }

  public setName(s: string) {
    this.name = s;
    return this;
  }
  
  public setVorname(s: string) {
    this.vorname = s;
    return this;
  }
  
  public setGeburtsDatum(s: Date) {
    this.geburtsDatum = s;
    return this;
  }
  
  public setDescription(s: string) {
    this.description = s;
    return this;
  }
  
  public setStrasse(s: string) {
    this.strasse = s;
    return this;
  }
  
  public setHausNummer(s: number) {
    this.hausNummer = s;
    return this;
  } 
  
  public setPlz(s: number) {
    this.plz = s;
    return this;
  }   

  public setLand(s: string) {
    this.land = s;
    return this;
  } 

}
