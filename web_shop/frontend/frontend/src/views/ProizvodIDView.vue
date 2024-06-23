<template>
  <div>
    <div id="ProizvodiById">
     <h1>Detaljan prikaz proizvoda</h1>
     <br> </br>
     <br> </br>
       <br> </br>
     <br> </br>
      <br> </br>
     <br> </br>
     
       <table id="proizvodiId">
         <tr>
          <th>Naziv</th>
          <th>Opis</th>
          <th>Kategorija</th>
          <th>Cena</th>
          <th>Slika </th>
          <th>Tip prodaje</th>
         </tr>
         <tr v-if="proizvod && Object.keys(proizvod).length > 0">
          <td>{{ proizvod.naziv }}</td>
          <td>{{ proizvod.opis }}</td>
          <td>{{ proizvod.kategorija ? proizvod.kategorija.naziv : '' }}</td>
          <td>{{ proizvod.cena }}</td>
          <td>{{ proizvod.slika }}</td>
          <td>{{ proizvod.tipProdaje }}</td>
           <td>
        </td>
        </tr>
       
 
       </table>
 
     <br />
 
   </div>
   </div>
 
 </template>
 
 
 <script>

//import axios from "axios";
export default {
  name: "ProizvodIDView",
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

    fetch("http://localhost:8080/api/proizvodId/" +  this.$route.query.id, {
      credentials: "include",
    })
      .then((response) => response.json())
      .then((data) => {
        console.log("Success:", data);
        this.proizvod = data;
      })
      .catch((error) => {
        console.error("Error:", error);
        alert("Failed to fetch product data.")
      });
  },
};

 </script>
 
 
 <style>
 #DetaljanPrikazProizvoda h1 {
   color: #aa5ced;
 }
 
 h3 {
   color: #aa5ced;
 }
 
 
 
 #proizvodiId th {
   padding-top: 12px;
   padding-bottom: 12px;
   text-align: left;
   background-color: #aa5ced;
   color: white;
 }
 
 #proizvodiId td,
 #proizvodiId th {
   border: 1px solid #ddd;
   padding: 8px;
 }
 
 #proizvodiId tr:nth-child(even) {
   background-color: #f2f2f2;
 }
 
 #proizvodiId tr:hover {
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