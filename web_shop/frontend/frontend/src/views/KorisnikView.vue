<template>
  <br> </br>
  <a type="button" href="/home" class="btnn">Home page</a>
  <br> </br>
  <br> </br>
  <a type="button" href="/" class="btnn"> Welcome page</a>
    

     <div id="sviKorisnici">
    <h1>Korisnici</h1>
    <!--button v-on:click="azuriranjeProfila()">Azuriraj profil</button>  -->
    <br> </br>
    <br> </br>
    <br /><br />
    <div class="container-korisnici">
      <table id="korisnici">
        <tr>
          <th>Ime</th>
          <th>Prezime</th>
          <th>Korisnicko Ime</th>
          <th>Profil</th>
        </tr>
        <tr v-for="korisnik in korisnici" :key="korisnik.id">
          <td>{{ korisnik.ime }}</td>
          <td>{{ korisnik.prezime }}</td>
          <td>{{ korisnik.korisnickoIme }}</td>
          <td>
            <button v-on:click="profilKorisnika(korisnik)">Vidi profil</button>
          </td>
        </tr>

      </table>
    </div>

    <br />

  </div>



</template>

<script>
import axios from "axios"
//import KorisniciComp from "../components/KorisniciComp.vue";
export default {
  name: "KorisniciView",
  //components: { KorisniciComp },
  data: function () {
    return {
      korisnik: {},
      korisnici:[]
    };
  },

  mounted: function () {
    //primer axios poziva
    axios
      .get("http://localhost:8080/api/korisnici", { withCredentials: true })
      .then((res) => {
        this.korisnici = res.data;
      })
      .catch((err) => {
        console.log(err);
      });
  },
  methods: {
    /*azuriranjeProfila(){
        this.$router.push("/korisnici/azuriranje-profila");
    },  */

    profilKorisnika: function (korisnik) {
      console.log("Selected user:", korisnik);
      console.log("User role:", korisnik.uloga);
      
      if(korisnik.uloga=='PRODAVAC'){
        console.log("Id:", korisnik.id);
        this.$router.push("/korisnici/prikaz-profila-prodavca/?id="+ korisnik.id);
      }else if(korisnik.uloga=='KUPAC'){
        console.log("Id:", korisnik.id);
        this.$router.push("/korisnici/prikaz-profila-kupca/?id=" + korisnik.id);
      }else{
          alert("Ovaj korisnik je administrator");
      }
    } 



  },
};


</script>


<style>
#sviKorisnici h1 {
  color: #a34caf;
}

h3 {
  color: #a34caf;
}

.container-korisnici {
  display: flex;
  justify-content: center;
}  

#korisnici th {
  padding-top: 12px;
  padding-bottom: 12px;
  text-align: left;
  background-color: #a34caf;
  color: white;
}

#korisnici td,
#korisnici th {
  border: 1px solid #ddd;
  padding: 8px;
}

#korisnici tr:nth-child(even) {
  background-color: #f2f2f2;
}

#korisnici tr:hover {
  background-color: #ddd;
}

.card {
  box-shadow: 0 4px 8px 0 rgba(0, 0, 0, 0.2);
  max-width: 300px;
  margin: auto;
  text-align: center;
}

.title {
  color: grey;
  font-size: 18px;
}
</style>