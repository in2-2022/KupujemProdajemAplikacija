<template>
    <h1> Registracija </h1>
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
    <label for="uloga">Uloga:</label>
    <select v-model="korisnik.uloga">
        <option value="KUPAC">KUPAC</option>
        <option value="PRODAVAC">PRODAVAC</option>
     </select>
  
    <button v-on:click="registracija()">Registruj se</button>
 </template>


<script>

import axios from "axios";
export default {
  name: "RegistracijaView",
  data: function () {
    return {
     korisnik:{}
    };
  },
  methods: {
    registracija: function () {
    if (this.korisnik.ime && this.korisnik.prezime && this.korisnik.korisnickoIme && this.korisnik.mail &&
        this.korisnik.broj_telefona && this.korisnik.lozinka && this.korisnik.potvrda_lozinke && this.korisnik.uloga) {
      axios
        .post("http://localhost:8080/api/korisnici/registracija", this.korisnik, {
          withCredentials: true,
        })
        .then((res) => {
          console.log(res);
          this.$router.push("/login");             
        })
        .catch((err) => {
          console.log(err);
          alert("Something went wrong!");
        });
      }
        else {
            alert("Please fill out all fields.");
        }

      // fetch("http://localhost:8081/api/login", {
      //   method: "POST",
      //   credentials: "include",
      //   headers: {
      //     Accept: "application/json",
      //     "Content-type": "application/json",
      //   },
      //   body: JSON.stringify(this.employee),
      // })
      //   .then((response) => response.json)
      //   .then((data) => {
      //     console.log("Success : " + data);
      //     this.$router.push("/employees");
      //   })
      //   .catch((err) => {
      //     console.log("Error : " + err);
      //     alert(err);
      //   });
    },
  },
};
</script>


