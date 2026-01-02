import { defineComponent } from "vue";
import { RouterLink, RouterView } from "vue-router";

export default defineComponent({
  name: "App",
  components: {
    RouterLink,
    RouterView,
  },
  setup() {

    console.debug("APP_INFO:", __APP_INFO__);
    console.debug("APP_VERSION:", __APP_VERSION__);

    return {};
  },
});
