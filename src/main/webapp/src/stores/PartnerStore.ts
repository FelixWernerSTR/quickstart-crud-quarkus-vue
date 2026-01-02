import { defineStore } from "pinia";
import { RequestController } from "@/controllers/RequestController.ts";
import { RequestState } from "@/model/RequestState.model.ts";
import { PartnerDto } from "@/model/Partner.model.ts";

type State = {
  partnerDto: PartnerDto;
  partnerDtoList: Array<PartnerDto>;
  requestState: RequestState;
};


export const usePartner = defineStore("Partner", {
  state: (): State => ({
    partnerDto: PartnerDto.empty().setName("Max").setVorname("Mustermann"),
	partnerDtoList: Array.of<PartnerDto>(),
    requestState: RequestState.of().setRequestStatus("bereit").setCurrentMessage("")
  }),

  actions: {
	//all backend calls only with RequestController
    async partners(): Promise<void> {
        await new RequestController().partners();
    },
	
	async save(dto: PartnerDto): Promise<void> {
		await new RequestController().save(dto);
	},
	
	async delete(dto: PartnerDto): Promise<void> {
		await new RequestController().delete(dto);
	},
	
	async find(id: number): Promise<void> {
		await new RequestController().find(id);
	},
	
	setPartnerDto(newDto: PartnerDto) {
	  Object.assign(this.partnerDto, newDto);
	},
	setPartnerDtoList(newPartnerDtoList: PartnerDto[]) {
	  this.partnerDtoList=newPartnerDtoList;
	},
	getPartnerDtoList() {
	  return this.partnerDtoList;
	},

  },
});

