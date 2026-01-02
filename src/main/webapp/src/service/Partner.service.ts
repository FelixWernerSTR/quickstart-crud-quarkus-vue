import axios from "axios";

import { PartnerDto } from "@/model/Partner.model.ts";

const baseApiUrl = 'api/partners';

export default class PartnerService {
  
  private isRequestLoading = false;

  constructor(isRequestLoading: boolean) {
    this.isRequestLoading = isRequestLoading;
  }

  public setIsRequestLoading(loading: boolean): void {
    this.isRequestLoading = loading;
  }

  public getIsRequestLoading(): boolean {
    return this.isRequestLoading;
  }

  public find(id: number, abortSignal: AbortSignal): Promise<PartnerDto> {
    this.setIsRequestLoading(true);
    return new Promise<PartnerDto>((resolve, reject) => {
      axios
        .get(`${baseApiUrl}/${id}`, { signal: abortSignal })
        .then((res: any) => {
          this.setIsRequestLoading(false);
          resolve(res.data);
        })
        .catch((err: any) => {
          this.setIsRequestLoading(false);
          reject(err);
        });
    });
  }

  public retrieve(abortSignal: AbortSignal): Promise<PartnerDto[]> {
    this.setIsRequestLoading(true);
    return new Promise<PartnerDto[]>((resolve, reject) => {
      axios
        .get(baseApiUrl, { signal: abortSignal })
        .then((res: any) => {
          this.setIsRequestLoading(false);
          resolve(res.data);
        })
        .catch((err: any) => {
          this.setIsRequestLoading(false);
          reject(err);
        });
    });
  }

  public delete(id: number, abortSignal: AbortSignal): Promise<any> {
    this.setIsRequestLoading(true);
    return new Promise<any>((resolve, reject) => {
      axios
        .delete(`${baseApiUrl}/${id}`, { signal: abortSignal })
        .then((res: any) => {
          this.setIsRequestLoading(false);
          resolve(res.data);
        })
        .catch((err: any) => {
          this.setIsRequestLoading(false);
          reject(err);
        });
    });
  }

  public save(dto: PartnerDto, abortSignal: AbortSignal): Promise<PartnerDto> {
    this.setIsRequestLoading(true);
    return new Promise<PartnerDto>((resolve, reject) => {
      axios
        .post(`${baseApiUrl}`, dto , { signal: abortSignal })
        .then((res: any) => {
          this.setIsRequestLoading(false);
          resolve(res.data);
        })
        .catch((err: any) => {
          this.setIsRequestLoading(false);
          reject(err);
        });
    });
  }
  
  public update(dto: PartnerDto, abortSignal: AbortSignal): Promise<PartnerDto> {
    this.setIsRequestLoading(true);
    return new Promise<PartnerDto>((resolve, reject) => {
      axios
        .put(`${baseApiUrl}/${dto.id}`, dto , { signal: abortSignal })
        .then((res: any) => {
          this.setIsRequestLoading(false);
          resolve(res.data);
        })
        .catch((err: any) => {
          this.setIsRequestLoading(false);
          reject(err);
        });
    });
  }
  
  public logInfo(message: string): void {
    this.log(message, "info");
  }

  public logWarning(message: string): void {
    this.log(message, "warn");
  }

  public logError(message: string): void {
    this.log(message, "error");
  }

  private log(message: string, severity: "info" | "warn" | "error") {
    axios.post(`${baseApiUrl}/log/${severity}`, message, {
      headers: { "Content-Type": "text/plain" },
    });
  }

}
