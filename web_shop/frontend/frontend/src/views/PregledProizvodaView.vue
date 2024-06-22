<template>
    <div>
      <h2 style="text-align: center">Prikaz proizvoda</h2>
      <div class="card">
        <img alt="User" src="../assets/logo.png" />             <!--promeni sliku-->
        <h1>{{ proizvod.naziv }}</h1>
        <h1>{{ proizvod.opis }}</h1>
        <p class="title">{{ proizvod.kategorija }}</p>
        <br />
      </div>
    </div>
  </template>
  <script>
  
  //import axios from "axios";
  export default {
    name: "PregledProizvodaView",
    data: function () {
      return {
        proizvod: {},
      };
    },
    mounted: function () {
      /*axios
              .get("http://localhost:8081/api/employees/" + this.$route.query.id, { withCredentilas: true })
              .then((res) => {
                  this.employee = res.data
              })
              .catch((err) => {
                  console.log(err)
              })*/

      const tipProdaje = this.$route.query.tipProdaje;
  
      fetch("http://localhost:8081/api/proizvodiTP/${tipProdaje}",  {
        credentials: "include",
      })
        .then((response) => response.json())
        .then((data) => {
          console.log("Success:", data);
          this.proizvod = data;
        })
        .catch((error) => {
          console.error("Error:", error);
        });
    },
  };
  </script>
  