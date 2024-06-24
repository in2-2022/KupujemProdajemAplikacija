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
import MojiProizvodiNaProdajuView from '../views/MojiProizvodiNaProdajuView.vue'
import OceniKupcaView from '../views/OceniKupcaView.vue'
import PregledRecenzijaKupcaView from '../views/PregledRecenzijaKupcaView.vue'
import ProdavacRecenzijeKupcimaView from '../views/ProdavacRecenzijeKupcimaView.vue'
import PrijaviKupcaView from '../views/PrijaviKupcaView.vue'
import SveRecenzijeView from '../views/SveRecenzijeView.vue'
import SvePrijaveView from '../views/SvePrijaveView.vue'

import RegistracijaView from '../views/RegistracijaView.vue'
import PocetnaStranicaView from '../views/PocetnaStranicaView.vue'
import PregledSvihProizvodaView from '../views/PregledSvihProizvodaView.vue'
import ProizvodIDView from '../views/ProizvodIDView.vue'
import PretragaFiltriranjeView from '../views/PretragaFiltriranjeView.vue'
import PretragaNazivOpisView from '../views/PretragaNazivOpisView.vue'
import PretragaCenaView from '../views/PretragaCenaView.vue'
import PretragaTipProdajeView from '../views/PretragaTipProdajeView.vue'
import PretragaKategorijaView from '../views/PretragaKategorijaView.vue'
import PretragaSvihKategorijaView from '../views/PretragaSvihKategorijaView.vue'
import ProizvodiPoKategorijamaView from '../views/ProizvodiPoKategorijamaView.vue'
import OceniProdavcaView from '../views/OceniProdavcaView.vue'
import MojiKupljeniProizvodiView from '../views/MojiKupljeniProizvodiView.vue'
import KupiProizvodView from '../views/KupiProizvodView.vue'
import DajPonuduView from '../views/DajPonuduView.vue'
import KupacRecenzijeProdavcimaView from '../views/KupacRecenzijeProdavcimaView.vue'
import PregledRecenzijaProdavcaView from '../views/PregledRecenzijaProdavcaView.vue'
import PrijaviProdavcaView from '../views/PrijaviProdavcaView.vue'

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
    path: '/pretraga-filtriranje',
    name: 'pretraga-filtriranje',
    component: PretragaFiltriranjeView
  },
  {
    path: '/pretraga-naziv-opis',
    name: 'pretraga-naziv-opis',
    component: PretragaNazivOpisView
  },
  {
    path: '/pretraga-cena',
    name: 'pretraga-cena',
    component: PretragaCenaView
  },
  {
    path: '/pretraga-tipProdaje',
    name: 'pretraga-tipProdaje',
    component: PretragaTipProdajeView
  },
  {
    path: '/pretraga-kategorija',
    name: 'pretraga-kategorija',
    component: PretragaKategorijaView
  },
  {
    path: '/pretraga-svih-kategorija',
    name: 'pretraga-svih-kategorija',
    component: PretragaSvihKategorijaView
  },
  {
    path: '/kategorija',
    name: 'kategorija',
    component: ProizvodiPoKategorijamaView
  },
  {
    path: '/proizvodi/proizvodId',
    name: 'proizvodId',
    component: ProizvodIDView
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
  } ,

  {
    path: '/moji-proizvodi-na-prodaju',
    name: 'moji-proizvodi-na-prodaju',
    component: MojiProizvodiNaProdajuView
  },

  {
    path: '/oceni-kupca/proizvod',
    name: 'oceni-kupca',
    component: OceniKupcaView
  },

  {
    path: '/recenzija-kupca/proizvod/:proizvodId/kupac/:kupacId',
    name: 'recenzija-kupca',
    component: PregledRecenzijaKupcaView
  },

  {
    path: '/prodavac-pregled-mojih-recenzija',
    name: 'prodavac-pregled-mojih-recenzija',
    component: ProdavacRecenzijeKupcimaView
  },

  {
    path: '/podnesi-prijavu/kupac/:proizvodKorisnickoIme',
    name: 'podnesi-prijavu-kupac',
    component: PrijaviKupcaView
  },
  {
    path: '/moji-kupljeni-proizvodi',
    name: 'moji-kupljeni-proizvodi',
    component: MojiKupljeniProizvodiView
  },
  {
    path: '/oceni-prodavca/proizvod',
    name: 'oceni-prodavca',
    component: OceniProdavcaView
  },
  {
    path: '/kupi-proizvod',
    name: 'kupi-proizvod',
    component: KupiProizvodView
  },
  {
    path: '/daj-ponudu/proizvod',
    name: 'daj-ponudu',
    component: DajPonuduView
  },
  {
    path: '/recenzija-prodavca/proizvod/:proizvodId/prodavac/:prodavacId',
    name: 'recenzija-prodavca',
    component: PregledRecenzijaProdavcaView
  },

  {
    path: '/kupac-pregled-mojih-recenzija',
    name: 'kupac-pregled-mojih-recenzij',
    component: KupacRecenzijeProdavcimaView
  },
  {
    path: '/podnesi-prijavu/prodavac/:proizvodKorisnickoIme',
    name: 'podnesi-prijavu-prodavac',
    component: PrijaviProdavcaView
  },

  {
    path: '/recenzije/sve-recenzije',
    name: 'sve-recenzije',
    component: SveRecenzijeView
  },

  {
    path: '/prijave/sve-prijave',
    name: 'sve-prijave',
    component: SvePrijaveView
  }



]

const router = createRouter({
  history: createWebHistory(process.env.BASE_URL),
  routes
})

export default router
