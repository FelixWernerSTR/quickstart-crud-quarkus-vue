import { createRouter, createWebHistory } from 'vue-router'
import PartnerDetails from '../views/PartnerDetailsView.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'home',
      component: PartnerDetails,
    },
	{
	  path: '/partner-details',
	  name: 'PartnerDetails',
	  component: () => import('../views/PartnerDetailsView.vue'),
	},
	{
	  path: '/partner-edit',
	  name: 'PartnerEdit',
	  component: () => import('../views/PartnerEditView.vue'),
	},
	{
	  path: '/partner-list',
	  name: 'PartnerList',
	  component: () => import('../views/PartnerListView.vue'),
	},
  ],
})

export default router
