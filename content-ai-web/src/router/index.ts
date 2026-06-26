import { createRouter, createWebHistory } from 'vue-router'
import HomePage from '../pages/home/HomePage.vue'
import GeneratePage from '../pages/generate/GeneratePage.vue'
import HistoryPage from '../pages/history/HistoryPage.vue'
import AdminPage from '../pages/admin/AdminPage.vue'

const router = createRouter({
  history: createWebHistory(),
  routes: [
    { path: '/', name: 'home', component: HomePage },
    { path: '/generate', name: 'generate', component: GeneratePage },
    { path: '/history', name: 'history', component: HistoryPage },
    { path: '/admin', name: 'admin', component: AdminPage },
  ],
  scrollBehavior: () => ({ top: 0 }),
})

export default router
