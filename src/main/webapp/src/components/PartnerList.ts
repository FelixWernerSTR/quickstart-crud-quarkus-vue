import { defineComponent, watch } from "vue";
import { storeToRefs } from "pinia";
import { usePartner } from "@/stores/PartnerStore.ts";
import { useRouter } from "vue-router";
import { PartnerDto } from "@/model/Partner.model.ts";


export default defineComponent({
  name: "PartnerList",
  components: {
  },
  setup() {
	const router = useRouter();
    const partnerStore = usePartner();
    const { partnerDto, partnerDtoList, requestState } = storeToRefs(partnerStore);
	
    partnerStore.partners();

    async function partners() {
     await partnerStore.partners();
    }
	
	async function createNew() {
	 await router.push("/partner-edit");
	}
	
	async function openDetails(dto: PartnerDto) {
	 console.debug("dto:" , dto);
	 partnerStore.setPartnerDto(dto);
	 await router.push("/partner-details");
	}
	
	async function openEdit(dto: PartnerDto) {
	 console.debug("dto:" , dto);
	 partnerStore.setPartnerDto(dto);
	 await router.push("/partner-edit");
	}
	
	async function deletePartner(dto: PartnerDto) {
	 await partnerStore.delete(dto);
	 await partnerStore.partners();
	}

    //https://runthatline.com/pinia-watch-state-getters-inside-vue-components/
    watch(partnerDto, () => {
      console.debug('partnerDto ref changed!')
    })
	
	watch(partnerDtoList, () => {
	  console.debug('partnerDtoList ref changed!')
	})

    return {
      partnerDtoList,
      requestState,
      partners,
	  createNew,
	  openDetails,
	  openEdit,
	  deletePartner
    };
  },
});
