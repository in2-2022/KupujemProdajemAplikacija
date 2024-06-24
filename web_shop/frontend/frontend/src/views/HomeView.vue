
<template>
  <div id="home">
  <h1>Home page</h1>
      <br> </br>
     <br> </br>
      <br> </br>

      <img alt="Slika" src="../assets/onlineshop.png"  width="400" 
      height="300" />
      <br> </br>
      <br> </br>
      <br> </br>
      <br> </br>
  <a type="button" href="/" class="btn"> Welcome page</a>
  <br> </br>
  <br> </br>
  <a type="button" href="/korisnici" class="btn">Korisnici</a>
  <br> </br>
  <br> </br>
  <button v-on:click="azuriranjeProfila()">Azuriraj svoj profil</button>
  <br> </br>
  <br> </br>
  <button v-on:click="logout">Log out</button>
  </div>

  <div v-if="korisnik && korisnik.uloga === 'PRODAVAC'" id="prodavciFunkcije">
  <h1>Za Prodavce</h1>
  <button v-on:click="dodajProizvod">Postavi Prodaju</button>
  <br> </br>
  <br> </br>
  <button v-on:click="mojiProizvodiNaProdaju">Moji Proizvodi Na Prodaju</button>

  <br> </br>
  <br> </br>
  <button v-on:click="pregledRecenzijaProdavac">Moje Recenzije Date Kupcima</button>
  </div>

  <br> </br>
  <br> </br>


  <div v-if="korisnik && korisnik.uloga === 'KUPAC'" id="kupciFunkcije">
  <h1>Za Kupce</h1>

  <br> </br>
  <br> </br>


  <button v-on:click="mojiKupljeniProizvodi">Moji Kupljeni Proizvodi </button>
  <br> </br>
  <br> </br>
    <button v-on:click="kupiProizvod"> Kupovina Proizvoda </button>
    <br> </br>
  <br> </br>
  <button v-on:click="pregledRecenzijaKupac">Moje Recenzije Date Prodavcima</button>
  </div>
  <br> </br>
  <br> </br>





  <div v-if="korisnik && korisnik.uloga === 'ADMINISTRATOR'" id="adminFunkcije">
  <h1>Za Administratore</h1>
  <button v-on:click="getRecenzije">Sve Recenzije </button>
  <br> </br>
  <br> </br>
  <button v-on:click="getPrijavaProfila">Sve Prijave Profila </button>
  </div>

</template>

<script>
import axios from "axios";
export default {
  name: "HomeView",
  data: function () {
    return {
      korisnik: {},
    };
  },

  mounted() {
      this.prijavljeniKorisnik();
    },


  methods:{

    prijavljeniKorisnik:function(){
       axios
        .get("http://localhost:8080/api/korisnici/prijavljeni-korisnik", { withCredentials: true })
        .then((res) => {
          this.korisnik = res.data;
        })
        .catch((err) => {
          console.log(err);
        });
    },

    azuriranjeProfila(){
        this.$router.push("/korisnici/azuriranje-profila");
    },

  dodajProizvod: function () {
      if (this.korisnik.uloga === 'KUPAC') {
        alert("Ova je funkcija samo za prodavce");
    } else {
        this.$router.push("/dodavanje-proizvoda");
    }
    },

    mojiProizvodiNaProdaju:function(){
      this.$router.push("/moji-proizvodi-na-prodaju");
    },

    mojiKupljeniProizvodi:function(){
      this.$router.push("/moji-kupljeni-proizvodi");
    },

    kupiProizvod:function () {
      this.$router.push("/kupi-proizvod");
    },

    pregledRecenzijaKupac:function () {
      this.$router.push("/kupac-pregled-mojih-recenzija");
    },

    logout:function(){
      axios
        .post("http://localhost:8080/api/korisnici/logout", {}, { withCredentials: true })
        .then((res) => {
          console.log(res);
          this.$router.push("/");
        })
        .catch((err) => {
          console.log(err);
          alert("Something went wrong!");
        });
    },

    pregledRecenzijaProdavac:function(){
      this.$router.push("/prodavac-pregled-mojih-recenzija");
    },

    getRecenzije:function(){
      this.$router.push("/recenzije/sve-recenzije");
    },

    getPrijavaProfila:function(){
      this.$router.push("/prijave/sve-prijave");
    }
},
};
</script>


<style >
body {
  background-color: #e7cfff; 
  margin: 0;
  font-family: Arial, sans-serif;
}

#home {
  text-align: center;
  padding: 20px;
}

#home h1 {
  color: #5c1054;
}

#prodavciFunkcije h1,
#kupciFunkcije h1,
#adminFunkcije h1 {
  color: #851179;
}

</style>







