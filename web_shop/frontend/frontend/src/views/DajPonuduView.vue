<template>
    

    <img alt="Shop" src="../assets/offer.png"  width="450" 
        height="350" />
  
    <br> </br>
    <br> </br>

    <label for="ponuda">Ponuda:</label>
    <input v-model="ponuda.cena" /> </br>
  
    <button v-on:click="dodajPonudu()">dodaj ponudu</button>
  </template>
  
  <script>
  import axios from "axios"
  export default {
    name: "DajPonuduView",
    data: function () {
      return {
        ponuda: {},
      };
    },
  
    methods:{
      dodajPonudu:function(){
        axios
          .post("http://localhost:8080/api/korisnici/kupovina-proizvoda-aukcija/"+ this.$route.query.id + "/" + this.ponuda.cena, 
          this.ponuda, { withCredentials: true })
          .then((res) => {
            console.log(res);
            this.$router.push("/kupi-proizvod");
          })
          .catch((err) => {
            console.log(err);
            alert("Morate ponuditi vecu cenu od najvece na aukciji.");
          });  
      }
    },
  };
  </script>
  