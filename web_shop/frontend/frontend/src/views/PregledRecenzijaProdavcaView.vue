<template>
  <div id="recenzijeProdavca">
     <h1>Recenzije prodavca</h1>
     <br> </br>
     <br> </br>
     <div class="container-recenzije">
       <table id="recenzije">
         <tr>
           <th>Ocena</th>
           <th>Komentar</th>
           <th>Datum recenzije</th>
           <th>Id korisnika koji je dao recenziju</th>
         </tr>
         <tr v-for="recenzija in recenzije" :key="recenzija.id">
           <td>{{ recenzija.ocena }}</td>
           <td>{{ recenzija.komentar }}</td>
           <td>{{ recenzija.datum_recenzije }}</td>
           <td>{{ recenzija.korisnik_koji_je_dao_recenzijuId }}</td>
         </tr>
 
       </table>
     </div>
 
     <br />
 
   </div>
 
 </template>
 
 
 <script>
 
 import axios from "axios";
 export default {
   name: "PregledRecenzijaProdavcaView",
   data: function () {
     return {
       recenzija: {},
       recenzije:[],
     };
   },
 
   mounted:function(){
     const proizvodId = this.$route.params.proizvodId;
     const prodavacId = this.$route.params.prodavacId;
     axios
         .get("http://localhost:8080/api/proizvod/" + proizvodId +"/pregled-recenzije-prodavca/" + prodavacId , { withCredentials: true })
         .then((res) => {
             this.recenzije= res.data;
         })
     
        .catch((err) => {
            if (err.response && err.response.status === 403) {
             alert("Morate prvo oceniti prodavca da bi videli njegovu recenziju");
           this.errorMessage = "Ne može";
         } else if(err.response && err.response.status === 404){
             alert("Prodavac nije dao recenzije");
           }  else if(err.response && err.response.status === 403){
             alert("Niste ocenili prodavca");
           }  else if(err.response && err.response.status === 400){
             alert("Proizvod nije kupljen");
           } else if(err.response && err.response.status === 417){
             alert("Kupac nije dao recenziju");
           }  else {
             alert("Something went wrong");
           console.log(err);
         }
         });
   },
 };

 
 </script>
 
 
 <style scoped>
 #recenzijeKupca h1 {
   color: #6b2bd9;
 }
 
 h3 {
   color: #6b2bd9;
 }
 
 .container-recenzije {
   display: flex;
   flex-direction: column;
   align-items: flex-start;
 }
 
 #recenzije {
   width: 100%;
   border-collapse: collapse;
 }
 
 #recenzije th {
   padding-top: 12px;
   padding-bottom: 12px;
   text-align: left;
   background-color: #6b2bd9;
   color: white;
 }
 
 #recenzije td,
 #recenzije th {
   border: 1px solid #ddd;
   padding: 8px;
 }
 
 #recenzije tr:nth-child(even) {
   background-color: #f2f2f2;
 }
 
 #recenzije tr:hover {
   background-color: #ddd;
 }
 </style>