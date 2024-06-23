<template>
    <div>
      <div id="sviProizvodiKat">
       <h1>Prikaz proizvoda kategorije</h1>
         <br> </br>
       <br> </br>
        <br> </br>
       <br> </br>
       <div class="container-proizvodiKat">
         <table id="proizvodiKat">
           <tr>
          <!--<th> ID</th>-->
             <th>Naziv</th>
             <th>Opis</th>
           </tr>
           <tr v-for="proizvod in proizvodi ":key="proizvod.id">
            <!--<td> {{ proizvod.id }}</td>-->
             <td>{{ proizvod.naziv}}</td>
             <td>{{ proizvod.opis }}</td>
             <td>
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
     name: "ProizvodiPoKategorijama",
     data: function () {
       return {
         proizvod: {},
         proizvodi:[],
       };
     },
     mounted: function () {
           axios
           .get("http://localhost:8080/api/kategorija/" + this.$route.query.naziv , { withCredentials: true })
           .then((res) => {
               this.proizvodi = res.data;
           })
       
           .catch((err) => {
             console.log(err);
             alert("Something went wrong!");
           });
   
     }
  };
   
   </script>
   
   
   <style>
   #SviProizvodiKat h1 {
     color: #aa5ced;
   }
   
   h3 {
     color: #aa5ced;
   }
   
   .container-proizvodiKat {
     display: flex;
     justify-content: center;
   }  
   
   #proizvodiKat th {
     padding-top: 12px;
     padding-bottom: 12px;
     text-align: left;
     background-color: #aa5ced;
     color: white;
   }
   
   #proizvodiKat td,
   #proizvodiKat th {
     border: 1px solid #ddd;
     padding: 8px;
   }
   
   #proizvodiKat tr:nth-child(even) {
     background-color: #f2f2f2;
   }
   
   #proizvodiKat tr:hover {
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