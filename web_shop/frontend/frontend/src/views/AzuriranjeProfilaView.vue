<template>
  <label for="ime">Ime:</label>
  <input v-model="korisnik.ime" /><br />
  <label for="prezime">Prezime:</label>
  <input v-model="korisnik.prezime" /><br />
  <label for="korisnickoIme">KorisnickoIme:</label>
  <input v-model="korisnik.korisnickoIme" /><br />
  <label for="mail">Email:</label>
  <input v-model="korisnik.mail" /><br />
  <label for="broj_telefona">Broj telefona:</label>
  <input v-model="korisnik.broj_telefona" /><br />
  <label for="lozinka">Lozinka:</label>
  <input type="password" v-model="korisnik.lozinka" /><br />
  <label for="potvrda_lozinke">Potvrda lozinke:</label>
  <input type="password" v-model="korisnik.potvrda_lozinke" /><br />  
  <label for="datum_rodjenja">Datum rodjenja:</label>
  <input type="date" v-model="korisnik.datum_rodjenja" /><br />
  <label for="profilna_slika">Profilna slika:</label>
  <input v-model="korisnik.profilna_slika" /><br />
  <label for="opis">Opis profila:</label>
  <input v-model="korisnik.opis" /><br /> 
  <label for="uloga">Uloga:</label>
  <input v-model="korisnik.uloga" /><br />

  <button v-on:click="azuriranjeProfila()">azuriraj</button>
</template>


<script>
import axios from "axios"
export default {
  name: "AzuriranjeProfilaView",
  data: function () {
    return {
      korisnik: {},
    };
  },
  methods: {
 /*mounted() {
      this.azuriranjeProfila();
    },  
      azuriranjeProfila(){
      axios
        .put("http://localhost:8080/api/korisnici/azuriranje-profila", this.korisnik, { withCredentials: true })
        .then((res) => {
          console.log(res);
          this.$router.push("/home");
        })
        .catch((err) => {
          console.log(err);
          alert("Something went wrong!");
        });  
      }     */
azuriranjeProfila:function(){
      fetch("http://localhost:8080/api/korisnici/azuriranje-profila", {
         method: "PUT",
         credentials: 'include',
         headers: {
           Accept: "application/json",
           "Content-type": "application/json",
         },
         body: JSON.stringify(this.korisnik),  
       })
       
         .then((response) => response.json)
         .then((data) => {
           console.log("Success : " + data);
           this.$router.push("/home");
         })
         .catch((err) => {
           console.log("Error : " + err);
           alert(err);
         });    
}     
  },
};
</script>