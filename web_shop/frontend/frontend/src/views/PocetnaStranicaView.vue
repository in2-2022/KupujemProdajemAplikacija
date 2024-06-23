<template>
    <h1>Welcome</h1>
    <img alt="User" src="../assets/shopping-cart.png"  width="350" 
     height="300" />
     <br> </br>
  
    <button v-on:click="login"> Login </button>
    <!--<a type="button" href="/login" class="btn"> Login </a>-->
    <br> </br>
    <br> </br>
    <button v-on:click="registracija"> Registracija </button>
    <br> </br>
    <br> </br>
    <button v-on:click="pregledSvihProizvoda"> Pregled svih proizvoda </button>
    <br> </br>
    <br> </br>
    <button v-on:click="pretragaKategorija"> Pregled i pretraga kategorija </button>
    <br> </br>
    <br> </br>
    <button v-on:click="pretragaIFiltriranje"> Pretraga i filtriranje proizvoda </button>
    <!--<button v-on:click="logout">Log out</button>-->
  </template>
  
  <script>
  import axios from "axios";
  export default {
    name: "PocetnaStranicaView",
  
    methods:{
    
    login: function () {
        this.$router.push("/login");
      },
    
    registracija: function () {
        this.$router.push("/registracija");
    },
    
    pregledSvihProizvoda: function () {
        this.$router.push("/pregled-svih-proizvoda");
    },
    pretragaKategorija: function () {
        this.$router.push("/pretraga-svih-kategorija");
    },

    pretragaIFiltriranje: function () {
        this.$router.push("/pretraga-filtriranje");
    }
   
    


  
      /*logout:function(){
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
      }*/
  },
  };
  </script>