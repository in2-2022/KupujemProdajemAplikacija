<template>
    <h1> Pretraga i filtriranje proizvoda </h1>
  
    <button v-on:click="nazivOpis"> Pretraga po nazivu i opisu proizvoda </button>
    <br> </br>
    <br> </br>
    <button v-on:click="cena"> Filtriranje cena proizvoda </button>
    <br> </br>
    <br> </br>
    <button v-on:click="tipProdaje"> Pretraga proizvoda po tipu prodaje </button>
    <br> </br>
    <br> </br>
    <button v-on:click="kategorija"> Pretraga proizvoda po kategoriji </button>
  </template>
  
  <script>
  import axios from "axios";
  export default {
    name: "PretragaFiltriranjeView",
  
    methods:{

    nazivOpis: function () {
        this.$router.push("/pretraga-naziv-opis");
      },
    cena: function () {
        this.$router.push("/pretraga-cena");
      },
    tipProdaje: function () {
        this.$router.push("/pretraga-tipProdaje");
      },
    
    kategorija: function () {
        this.$router.push("/pretraga-kategorija");
      },
  
  },
  };
  </script>
  