import { createRouter, createWebHistory } from 'vue-router'
import DashboardView from '../views/DashboardView.vue'

import RegionalesView from '../views/RegionalesView.vue'
import CentrosView from '../views/CentrosView.vue'
import SedesView from '../views/SedesView.vue'
import AmbientesView from '../views/AmbientesView.vue'

const routes = [
  {
    path: '/',
    component: DashboardView,
    children: [
      {
        path: '',
        redirect: 'regionales'
      },
      {
        path: 'regionales',
        component: RegionalesView
      },
      {
        path: 'centros',
        component: CentrosView
      },
      {
        path: 'sedes',
        component: SedesView
      },
      {
        path: 'ambientes',
        component: AmbientesView
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router