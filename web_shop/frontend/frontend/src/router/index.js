import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '../views/HomeView.vue'
import LoginView from '../views/LoginView.vue'
import AzuriranjeProfilaView from '../views/AzuriranjeProfilaView.vue'
import KorisnikView from '../views/KorisnikView.vue'
import DodavanjeProdajeView from '../views/DodavanjeProdajeView.vue'

const routes = [
  {
    path: '/home',
    name: 'home',
    component: HomeView
  },
  {
    path: '/',
    name: 'login',
    component: LoginView
  },
  {
    path: '/korisnici',
    name: 'korisnici',
    component: KorisnikView
  },
 {
    path: '/korisnici/azuriranje-profila',
    name: 'azuriranje-profila',
    component: AzuriranjeProfilaView
  },
  {
    path: '/dodavanje-proizvoda',
    name: 'dodajProizvod',
    component: DodavanjeProdajeView
  }  


]

const router = createRouter({
  history: createWebHistory(process.env.BASE_URL),
  routes
})

export default router
