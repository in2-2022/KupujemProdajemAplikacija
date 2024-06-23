
<template>
  <h1>Home page</h1>

  <a type="button" href="/korisnici" class="btn">Korisnicke funkcije</a>
  <br> </br>
  <br> </br>
  <button v-on:click="dodajProizvod">Postavi prodaju</button>
  <br> </br>
  <br> </br>
  <button v-on:click="mojiProizvodiNaProdaju">Moji Proizvodi Na Prodaju</button>
  <br> </br>
  <br> </br>
  <button v-on:click="mojiKupljeniProizvodi">Moji Kupljeni Proizvodi </button>
  <br> </br>
  <br> </br>
  <button v-on:click="kupiProizvod"> Kupovina proizvoda </button>
  <br> </br>
  <br> </br>
  <button v-on:click="logout">Log out</button>
</template>

<script>
import axios from "axios";
export default {
  name: "HomeView",

  methods:{
  dodajProizvod: function () {
      this.$router.push("/dodavanje-proizvoda");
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
    }
},
};
</script>







<!--template>
  <h1>Welcome</h1>

  <a type="button" href="http://localhost:8080/api/korisnici/azuriranje-profila" class="btn">Azuriraj profil</a> 
  <a type="button" href="/azuriranjeProfila" class="btn">Azuriraj Profil</a>  
  <button v-on:click="azuriraj">Azuriraj Profil</button>   
</template>

<script>
export default {
  name: "HomeView",  

methods:{
  azuriraj: function () {
      this.$router.push("/azuriraj");
    }
},    
};
</script>   -->