import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '../views/HomeView.vue'
import LoginView from '../views/LoginView.vue';
import PregledProizvodaView from '../views/PregledProizvodaView.vue'

const routes = [
  {
    path: '/home',            //ovo su paths koje ćemo koristiti u komponentama da pozovemo ove metode
    name: 'home',
    component: HomeView
  },
  {
    path: '/',
    name: 'login',
    component: LoginView
  },
  {
    path: '/pregled-proizvoda',
    name: 'PregledProizvoda',
    component: PregledProizvodaView

  }


]

const router = createRouter({
  history: createWebHistory(process.env.BASE_URL),
  routes
})

export default router
