import { usePartner } from "@/stores/PartnerStore.ts";
import PartnerService from "@/service/Partner.service.ts";
import { PartnerDto } from "@/model/Partner.model.ts";

type Timeout = {
  callback: (...args: any[]) => void;
  seconds: number;
  id?: number | null;
};

export class RequestController {
  static readonly SERVICE_NICHT_ERREICHBAR_MESSAGE = "Der Partner-Service ist temporär nicht erreichbar, bitte melden Sie sich beim Administrator";
  private readonly store = usePartner();
  private readonly partnerService = new PartnerService(false);

  private timeouts: Timeout[] = [];

  public async partners(): Promise<void> {
    //locked-method
    if (this.store.requestState.isLoading()) {
      return;
    }
    this.store.requestState.setRequestStatus("Server Anfrage gestartet");
	
    const abortController = this.prepareRequest("PartnerService");
	try {
    const res = await this.partnerService.retrieve(abortController.signal);
    console.debug("PartnerService response:", res);
	this.store.setPartnerDtoList(res);
	  
    this.store.requestState.setRequestStatus("erfolgreich").setCurrentMessage("");
    } catch (e) {
      this.handleApiError(e, "PartnerService");
    }
  }
  
  public async save(dto: PartnerDto): Promise<void> {
    //locked-method
    if (this.store.requestState.isLoading()) {
      return;
    }
    this.store.requestState.setRequestStatus("Server Anfrage gestartet");

    const abortController = this.prepareRequest("PartnerService");
	  try {
		console.debug("dto:",dto);
		if(dto.id == null){
		    const res = await this.partnerService.save(dto, abortController.signal);
		    console.debug("PartnerService response:", res);
		    this.store.setPartnerDto(res);
		}else{
			const res = await this.partnerService.update(dto, abortController.signal);
			console.debug("PartnerService response:", res);
			this.store.setPartnerDto(res);
		}
    
    this.store.requestState.setRequestStatus("erfolgreich").setCurrentMessage("");
    } catch (e) {
      this.handleApiError(e, "PartnerService");
    }
  }
  
  public async delete(dto: PartnerDto): Promise<void> {
    //locked-method
    if (this.store.requestState.isLoading()) {
      return;
    }
    this.store.requestState.setRequestStatus("Server Anfrage gestartet");

    const abortController = this.prepareRequest("PartnerService");
    try {
  	console.debug("dto:",dto);
  	if(dto.id != null){
  	    const res = await this.partnerService.delete(dto.id, abortController.signal);
  	    console.debug("PartnerService response:", res);
    }
    
    this.store.requestState.setRequestStatus("erfolgreich").setCurrentMessage("");
    } catch (e) {
      this.handleApiError(e, "PartnerService");
    }
  }
  
  public async find(id: number): Promise<void> {
    //locked-method
    if (this.store.requestState.isLoading()) {
      return;
    }
    this.store.requestState.setRequestStatus("Server Anfrage gestartet");

    const abortController = this.prepareRequest("PartnerService");
    try {
  	console.debug("id:",id);

  	const res = await this.partnerService.find(id, abortController.signal);
  	console.debug("PartnerService response:", res);
  	this.store.setPartnerDto(res);

    this.store.requestState.setRequestStatus("erfolgreich").setCurrentMessage("");
    } catch (e) {
      this.handleApiError(e, "PartnerService");
    }
  }

  prepareRequest(endpoint: string) {
    const abortController = new AbortController();
    this.initTimeouts(abortController, endpoint);
    this.startTimeouts();
    return abortController;
  }

  private initTimeouts(abortController: AbortController, endpoint: string) {
    this.timeouts = [
      {
        seconds: 0,
        callback: () => {
          this.store.requestState.currentMessage = "Server-Anfrage gestartet...";
          this.partnerService.logInfo(`Request gegen ${endpoint} gestartet`);
        },
      },
      {
        seconds: 10,
        callback: () => {
          this.store.requestState.currentMessage = "Der Server braucht noch etwas länger...";
          this.partnerService.logInfo(`Der Request gegen ${endpoint} hat noch etwas länger gebraucht.`);
        },
      },
      {
        seconds: 30,
        callback: () => {
          this.store.requestState.currentMessage = RequestController.SERVICE_NICHT_ERREICHBAR_MESSAGE;
          this.partnerService.logWarning( `Der Request gegen ${endpoint} war nach 30s noch nicht beantwortet.`,);
        },
      },
      {
        seconds: 45,
        callback: () => {
          this.store.requestState.setRequestStatus("erfolglos");
          abortController.abort();
          console.debug(`Timeout: Der Request gegen ${endpoint} wurde abgebrochen.`);
        },
      },
    ];
  }

  handleApiError(error: any, serviceName: string) {
    console.debug("callRestService" + serviceName + " fehlgeschlagen!", error);
    this.store.requestState.setRequestStatus("erfolglos").setCurrentMessage("");
    this.clearTimeouts();
  }

  startTimeouts() {
    this.clearTimeouts();
    this.timeouts.forEach((timeout) => {
      timeout.id = setTimeout(() => {
        if (this.store.requestState.isLoading()) {
          timeout.callback();
        }
      }, timeout.seconds * 1000);
    });
  }

  clearTimeouts() {
    this.timeouts.forEach((timeout) => {
      if (timeout.id !== null && timeout.id !== undefined) {
        clearTimeout(timeout.id);
      }
      timeout.id = null;
    });
  }
}
