import { defineComponent, watch, ref } from "vue";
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
	const id = ref(0);
	
	async function find() {
	 console.log("find");
	 await partnerStore.find(id.value);
	}
    
    function partners() {
     partnerStore.partners();
    }
	
	async function edit() {
	  await router.push("/partner-edit");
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
	  backToList,
	  edit,
	  id,
	  find
    };
  },
});
