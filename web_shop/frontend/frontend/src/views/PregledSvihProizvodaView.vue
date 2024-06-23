<template>
    <div>
      <div id="sviProizvodi">
       <h1>Proizvodi na prodaju</h1>
       <br> </br>
       <br> </br>
       <img alt="Shop" src="../assets/shop.png"  width="500" 
        height="300" />
         <br> </br>
       <br> </br>
        <br> </br>
       <br> </br>
       <div class="container-proizvodi">
         <table id="proizvodi">
           <tr>
          <!--<th> ID</th>-->
             <th>Naziv</th>
             <th>Opis</th>
             <th>About</th>
           </tr>
           <tr v-for="proizvod in proizvodi ":key="proizvod.id">
            <!--<td> {{ proizvod.id }}</td>-->
             <td>{{ proizvod.naziv}}</td>
             <td>{{ proizvod.opis }}</td>
             <td>
            <button class="btnSeeMore" v-on:click="seeMore(proizvod)">
              Detaljan prikaz
            </button>
          </td>
           </tr>
   
         </table>
       </div>
   
       <br />
   
     </div>
     </div>
   
   </template>
   
   
   <script>
   import axios from "axios";
   export default {
     name: "PregledSvihProizvodaView",
     data: function () {
       return {
         proizvod: {},
         proizvodi:[],
       };
     },
     mounted: function () {
           axios
           .get("http://localhost:8080/api/proizvodi", { withCredentials: true })
           .then((res) => {
               this.proizvodi = res.data;
           })
       
           .catch((err) => {
             console.log(err);
             alert("Something went wrong!");
           });
   
     },

     methods: {
        seeMore:function(proizvod){       //ovde se desi greska
  
          this.$router.push("/proizvodi/proizvodId?id=" + proizvod.id);
       
    }
  }
  

   };
   
   </script>
   
   
   <style>
   #ProizvodiNaProdaju h1 {
     color: #aa5ced;
   }
   
   h3 {
     color: #aa5ced;
   }
   
   .container-proizvodi {
     display: flex;
     justify-content: center;
   }  
   
   #proizvodi th {
     padding-top: 12px;
     padding-bottom: 12px;
     text-align: left;
     background-color: #aa5ced;
     color: white;
   }
   
   #proizvodi td,
   #proizvodi th {
     border: 1px solid #ddd;
     padding: 8px;
   }
   
   #recenzije tr:nth-child(even) {
     background-color: #f2f2f2;
   }
   
   #proizvodi tr:hover {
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