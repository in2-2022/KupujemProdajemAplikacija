<template>
    <div>
      <div id="sveKategorije">
       <h1>Kategorije</h1>
       <br> </br>
       <br> </br>
       <img alt="Shop" src="../assets/category1.png"  width="500" 
        height="300" />
         <br> </br>
       <br> </br>
        <br> </br>
       <br> </br>
       <div class="container-kategorije">
         <table id="kategorije">
           <tr>
          <!--<th> ID</th>-->
             <th>Naziv</th>
             <th>Proizvodi</th>
           </tr>
           <tr v-for="kategorija in kategorije ":key="kategorija.id">
            <!--<td> {{ proizvod.id }}</td>-->
             <td>{{ kategorija.naziv}}</td>
            
             <td>
            <button class="btnSeeMore" v-on:click="seeMore(kategorija)">
              Prikaz proizvoda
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
     name: "PregledSvihKategorijaView",
     data: function () {
       return {
         kategorija: {},
         kategorije:[],
       };
     },
     mounted: function () {
           axios
           .get("http://localhost:8080/api/kategorije", { withCredentials: true })
           .then((res) => {
               this.kategorije = res.data;
           })
       
           .catch((err) => {
             console.log(err);
             alert("Something went wrong!");
           });
   
     },

     methods: {
        seeMore:function(kategorija){       //ovde se desi greska
  
            this.$router.push("/kategorija?naziv=" + kategorija.naziv);
       
    }
  }
  

   };
   
   </script>
   
   
   <style>
   #SveKategorije h1 {
     color: #aa5ced;
   }
   
   h3 {
     color: #aa5ced;
   }
   
   .container-kategorije {
     display: flex;
     justify-content: center;
   }  
   
   #kategorije th {
     padding-top: 12px;
     padding-bottom: 12px;
     text-align: left;
     background-color: #aa5ced;
     color: white;
   }
   
   #kategorije td,
   #kategorije th {
     border: 1px solid #ddd;
     padding: 8px;
   }
   
   #kategorije tr:nth-child(even) {
     background-color: #f2f2f2;
   }
   
   #kategorije tr:hover {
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