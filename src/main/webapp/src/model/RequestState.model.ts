type RequestStatus = "bereit" | "Server Anfrage gestartet" | "erfolgreich" | "erfolglos";

export class RequestState {
  constructor(
    public requestStatus: RequestStatus = "bereit",
    public currentMessage: string,
  ) {}

  static of() {
    return new RequestState("bereit", "");
  }

  public setRequestStatus(requestStatus: RequestStatus) {
    this.requestStatus = requestStatus;
    return this;
  }

  public setCurrentMessage(s: string) {
    this.currentMessage = s;
    return this;
  }

  public isWaitingForResponse() {
    return this.requestStatus === "Server Anfrage gestartet";
  }


  public isLoading() {
    return this.isWaitingForResponse();
  }
}
