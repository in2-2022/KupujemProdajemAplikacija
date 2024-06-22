import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '../views/HomeView.vue'
import LoginView from '../views/LoginView.vue'
import AzuriranjeProfilaView from '../views/AzuriranjeProfilaView.vue'
import KorisnikView from '../views/KorisnikView.vue'
import DodavanjeProdajeView from '../views/DodavanjeProdajeView.vue'
import KupacView from '../views/KupacView.vue'
import ProdavacView from '../views/ProdavacView.vue'
import KupljeniProizvodiView from '../views/KupljeniProizvodiView.vue'
import ProdavacProizvodiNaProdajuView from '../views/ProdavacProizvodiNaProdajuView.vue'
import KupacRecenzijeOdKorisnikaView from '../views/KupacRecenzijeOdKorisnikaView.vue'
import ProdavacRecenzijeOdKorisnikaView from '../views/ProdavacRecenzijeOdKorisnikaView.vue'

//import PregledProizvodaView from '../views/PregledProizvodaView.vue'
import RegistracijaView from '../views/RegistracijaView.vue'
import PocetnaStranicaView from '../views/PocetnaStranicaView.vue'
import PregledSvihProizvodaView from '../views/PregledSvihProizvodaView.vue'


const routes = [
  {
    path: '/',           
    name: 'pocetna-stranica',
    component: PocetnaStranicaView
  },
  {
    path: '/home',           
    name: 'home',
    component: HomeView
  },
  {
    path: '/login',
    name: 'login',
    component: LoginView
  },
  {
    path: '/registracija',
    name: 'registracija',
    component: RegistracijaView
  },
  {
    path: '/pregled-svih-proizvoda',
    name: 'pregled-svih-proizvoda',
    component: PregledSvihProizvodaView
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
    path: '/korisnici/prikaz-profila-kupca',
    name: 'prikaz-profila-kupca',
    component: KupacView
  },

  {
    path: '/korisnici/prikaz-profila-prodavca',
    name: 'prikaz-profila-prodavca',
    component: ProdavacView
  },

  {
    path: '/korisnici/kupljeni-proizvodi/kupac',
    name: 'kupljeni-proizvodi',
    component: KupljeniProizvodiView
  },

  {
    path: '/korisnici/proizvodi-na-prodaju/prodavac',
    name: 'proizvodi-na-prodaju',
    component: ProdavacProizvodiNaProdajuView
  },

  {
    path: '/korisnici/recenzije-od-korisnika/kupac',
    name: 'recenzije-od-korisnika-kupac',
    component: KupacRecenzijeOdKorisnikaView
  },

  {
    path: '/korisnici/recenzije-od-korisnika/prodavac',
    name: 'recenzije-od-korisnika-prodavac',
    component: ProdavacRecenzijeOdKorisnikaView
  },

  {
    path: '/dodavanje-proizvoda',
    name: 'dodajProizvod',
    component: DodavanjeProdajeView
  }
  /*{
    path: '/pregled-proizvoda',
    name: 'PregledProizvoda',
    component: PregledProizvodaView

  }*/


]

const router = createRouter({
  history: createWebHistory(process.env.BASE_URL),
  routes
})

export default router
