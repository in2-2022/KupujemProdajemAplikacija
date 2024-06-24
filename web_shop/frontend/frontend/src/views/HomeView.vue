
<template>
  <div id="home">
  <h1>HOME PAGE</h1>
      <br> </br>
     <br> </br>
      <br> </br>

      <img alt="Slika" src="../assets/onlineshop.png"  width="400" 
      height="300" />
      <br> </br>
      <br> </br>
      <br> </br>
      <br> </br>
  <a type="button" href="/" class="btnn"> Welcome page</a>
  <br> </br>
  <br> </br>
  <br> </br>
  <a type="button" href="/korisnici" class="btn">Korisnici</a>
  <br> </br>
  <br> </br>
  <button v-on:click="azuriranjeProfila()" class="btn">Azuriraj svoj profil</button>
  <br> </br>
  <br> </br>
  <button v-on:click="logout" class="btn">Log out</button>
  </div>

  <div v-if="korisnik && korisnik.uloga === 'PRODAVAC'" id="prodavciFunkcije">
  <h1>Za Prodavce</h1>
  <button v-on:click="dodajProizvod" class="btn">Postavi Prodaju</button>
  <br> </br>
  <br> </br>
  <button v-on:click="mojiProizvodiNaProdaju" class="btn">Moji Proizvodi Na Prodaju</button>

  <br> </br>
  <br> </br>
  <button v-on:click="pregledRecenzijaProdavac" class="btn">Moje Recenzije Date Kupcima</button>
  </div>

  <br> </br>
  <br> </br>


  <div v-if="korisnik && korisnik.uloga === 'KUPAC'" id="kupciFunkcije">
  <h1>Za Kupce</h1>

  <br> </br>
  <br> </br>


  <button v-on:click="mojiKupljeniProizvodi" class="btn">Moji Kupljeni Proizvodi </button>
  <br> </br>
  <br> </br>
    <button v-on:click="kupiProizvod" class="btn"> Kupovina Proizvoda </button>
    <br> </br>
  <br> </br>
  <button v-on:click="pregledRecenzijaKupac" class="btn">Moje Recenzije Date Prodavcima</button>
  </div>
  <br> </br>
  <br> </br>

  <div v-if="korisnik && korisnik.uloga === 'ADMINISTRATOR'" id="adminFunkcije">
  <h1>Za Administratore</h1>
  <button v-on:click="getRecenzije" class="btn">Sve Recenzije </button>
  <br> </br>
  <br> </br>
  <button v-on:click="getPrijavaProfila" class="btn">Sve Prijave Profila </button>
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


<style>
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

h2 {
  color: #851179;
}



.buttons {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 10px;
}

.btn {
  background-color: #612f5c;
  color: white;
  border: none;
  padding: 10px 20px;
  margin: 10px 0;
  text-decoration: none;
  cursor: pointer;
  border-radius: 5px;
  font-size: 16px;
}

.btn:hover {
  background-color: #851179;
}

#prodavciFunkcije,
#kupciFunkcije,
#adminFunkcije {
  margin-top: 40px;
}

button {
  margin: 10px 0;
}
</style>



<!--style >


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

</style>     -->







