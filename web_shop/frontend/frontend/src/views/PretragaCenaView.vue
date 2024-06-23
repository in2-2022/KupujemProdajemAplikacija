<template>
    <div>
      <div id="ProizvodiCena">
        <label for="pocetnaCena">Najniža cena:</label>
        <input v-model="cena1" /><br />
        <label for="cena2">Najviša cena:</label>
        <input v-model="cena2" /><br />

        <button v-on:click="pretragaC1C2()"> Pretraži </button>
         <br> </br>
       <br> </br>
        <br> </br>
       <br> </br>
       <div v-if="proizvodi.length > 0">
         <table id="proizvodiC1C2">
           <tr>
            <th>Naziv</th>
            <th>Opis</th>
            <th>Kategorija</th>
            <th>Cena</th>
            <th>Slika </th>
            <th>Tip prodaje</th>
           </tr>
           <tr v-for="proizvod in proizvodi" :key="proizvod.id">
            <td>{{ proizvod.naziv }}</td>
            <td>{{ proizvod.opis }}</td>
            <td>{{ proizvod.kategorija ? proizvod.kategorija.naziv : '' }}</td>
            <td>{{ proizvod.cena }}</td>
            <td>
              <img :src="proizvod.slika" alt="Product Image" width="100" v-if="proizvod.slika"/>
              <p v-else>No image available</p>
            </td>
            <td>{{ proizvod.tipProdaje }}</td>
             <td>
          </td>
          </tr>
     
   
         </table>
        </div>
       <!--<div v-else>
        <p>No products found.</p>
      </div>-->
   
     </div>
     </div>
   
   </template>
   
   
   <script>
  
  //import axios from "axios";
  export default {
    name: "PretragaCenaView",
    data: function () {
      return {
        proizvodi: [],
      };
    },
    //mounted: function () {
      /*axios
              .get("http://localhost:8081/api/employees/" + this.$route.query.id, { withCredentilas: true })
              .then((res) => {
                  this.employee = res.data
              })
              .catch((err) => {
                  console.log(err)
              })*/
  
    methods : {
     pretragaC1C2 : function () {
        const url = `http://localhost:8080/api/proizvodiC1C2/${encodeURIComponent(this.cena1)}/${encodeURIComponent(this.cena2)}`;
        
      fetch(url, {
         credentials: "include",
        })
        .then((response) => response.json())
        .then((data) => {
          console.log("Success:", data);
          this.proizvodi = data;
        })
        .catch((error) => {
          console.error("Error:", error);
          alert("Nema dostupnih ovakvih proizvoda.")
        });
    }
    },
  };
  
   </script>
   
   
   <style>
   #ProizvodiC1C2 h1 {
     color: #aa5ced;
   }
   
   h3 {
     color: #aa5ced;
   }
   
   
   
   #proizvodiC1C2 th {
     padding-top: 12px;
     padding-bottom: 12px;
     text-align: left;
     background-color: #aa5ced;
     color: white;
   }
   
   #proizvodiC1C2 td,
   #proizvodiC1C2 th {
     border: 1px solid #ddd;
     padding: 8px;
   }
   
   #proizvodiC1C2 tr:nth-child(even) {
     background-color: #f2f2f2;
   }
   
   #proizvodiC1C2 tr:hover {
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