import { defineComponent, watch } from "vue";
import { storeToRefs } from "pinia";
import { usePartner } from "@/stores/PartnerStore.ts";
import { useRouter } from "vue-router";

export default defineComponent({
  name: "PartnerEdit",
  components: {
  },
  setup() {
	const router = useRouter();
    const partnerStore = usePartner();
    const { partnerDto, partnerDtoList, requestState } = storeToRefs(partnerStore);
    
    function partners() {
     partnerStore.partners();
    }
	
	async function save() {
	 console.log("save");
	 await partnerStore.save(partnerDto.value);
	}
	
	async function reset(){
	 console.log("reset");
	 partnerDto.value.setId(null);
	}
	
	async function cancel() {
	 console.log("cancel");
	}
	
	async function backToList() {
	  await router.push("/partner-list");
	}

    //https://runthatline.com/pinia-watch-state-getters-inside-vue-components/
    watch(partnerDto.value, () => {
      console.debug('partnerDto ref changed!')
    })
	
	watch(partnerDtoList.value, () => {
	  console.debug('partnerDtoList ref changed!')
	})

    return {
      partnerDto,
      requestState,
      partners,
	  cancel,
	  save,
	  reset,
	  backToList
    };
  },
});
