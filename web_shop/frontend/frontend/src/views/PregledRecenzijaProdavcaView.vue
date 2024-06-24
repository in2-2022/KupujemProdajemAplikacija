<template>
    <div id="recenzijaKupca">
       <h1>Recenzija prodavca</h1>
       <br> </br>
       <br> </br>
       <div class="container-recenzija">
         <table id="recenzija">
           <tr>
             <th>Ocena</th>
             <th>Komentar</th>
             <th>Datum recenzije</th>
             <th>Id korisnika koji je dao recenziju</th>
           </tr>
           <tr>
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
         //recenzije:[],
       };
     },
   
     mounted:function(){
       const proizvodId = this.$route.params.proizvodId;
       const kupacId = this.$route.params.kupacId;
       axios
           .get("http://localhost:8080/api/proizvod/" + proizvodId +"/pregled-recenzije-kupca/" + kupacId , { withCredentials: true })
           .then((res) => {
               this.recenzija= res.data;
           })
       
          .catch((err) => {
              if (err.response && err.response.status === 403) {
               alert("Morate prvo oceniti kupca da bi videli njegovu recenziju");
             this.errorMessage = "Ne može";
           } else if(err.response && err.response.status === 404){
               alert("Niste prodali ovaj proizvod ovom kupcu");
             }  else if(err.response && err.response.status === 409){
               alert("Niste prodali ovaj proizvod");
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
   #recenzijaKupca h1 {
     color: #6b2bd9;
   }
   
   h3 {
     color: #6b2bd9;
   }
   
   .container-recenzija {
     display: flex;
     flex-direction: column;
     align-items: flex-start;
   }
   
   #recenzija {
     width: 100%;
     border-collapse: collapse;
   }
   
   #recenzija th {
     padding-top: 12px;
     padding-bottom: 12px;
     text-align: left;
     background-color: #6b2bd9;
     color: white;
   }
   
   #recenzija td,
   #recenzija th {
     border: 1px solid #ddd;
     padding: 8px;
   }
   
   #recenzija tr:nth-child(even) {
     background-color: #f2f2f2;
   }
   
   #recenzija tr:hover {
     background-color: #ddd;
   }
   </style>