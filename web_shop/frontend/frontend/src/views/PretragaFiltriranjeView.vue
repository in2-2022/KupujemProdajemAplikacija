<template>
    <h1> Pretraga i filtriranje proizvoda </h1>
    <br> </br>
    <br> </br>
  
    <button class="btn-customm" v-on:click="cena"> Filtriranje cena proizvoda </button>
    <br> </br>
    <br> </br>
    <button class="btn-customm" v-on:click="kategorija"> Pretraga proizvoda po kategoriji </button>
    <br> </br>
    <br> </br>
    <button class="btn-customm" v-on:click="tipProdaje"> Pretraga proizvoda po tipu prodaje </button>
    <br> </br>
    <br> </br>
    <button class="btn-customm" v-on:click="nazivOpis"> Pretraga po nazivu i opisu proizvoda </button>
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

  <style>
.button-container {
  display: flex;
  flex-direction: column;
  align-items: center;
}

.btn-customm {
  width: 20%;
  padding: 8px;
  margin: 8px 0;
  font-size: 16px;
  font-weight: 400;
  color: #fff;
  background-color: #8b5d8f; 
  border: none;
  border-radius: 5px;
  transition: background-color 0.3s ease;
  text-transform: uppercase;
}

.btn-customm:hover {
  background-color: #c95591; 
}

.btn-customm:focus {
  outline: none;
}

  </style>
  