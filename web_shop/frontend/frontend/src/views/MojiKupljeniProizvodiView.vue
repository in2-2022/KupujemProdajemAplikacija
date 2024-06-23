<template>

    <div id="sviMojiProizvodi">
   <h1>Moji kupljeni proizvodi</h1>
   <br> </br>
   <br /><br />
   <div class="container-proizvodi">
     <table id="proizvodi">
       <tr>
         <th>Naziv</th>
         <th>Opis</th>
         <th>Slika</th>
         <th>Cena</th>
         <th>Kategorija</th>
         <th>Tip prodaje</th>
         <th>Datum objavljivanja</th>
         <th>Oceni prodavca</th>

       </tr>
       <tr v-for="proizvod in proizvodi" :key="proizvod.id">
         <td>{{ proizvod.naziv }}</td>
         <td>{{ proizvod.opis }}</td>
         <td>{{ proizvod.slika }}</td>
         <td>{{ proizvod.cena }}</td>
         <td>{{ proizvod.kategorija.naziv }}</td>
         <td>{{ proizvod.tipProdaje }}</td>
         <td>{{ proizvod.datum_objavljivanja }}</td>
         
        
        <button v-on:click="dodajOcenuProdavcu(proizvod)"> Oceni prodavca </button>
  
       </tr>

     </table>

       <br> </br>
       <br> </br>
       <br> </br>

   </div>

   <br />

 </div>

</template>


<script>
import axios from "axios"
export default {
 name: "MojiKupljeniProizvodiView",
 data: function () {
   return {
     proizvodi:[],

   };
 },

 mounted: function () {
   //primer axios poziva
   axios
     .get("http://localhost:8080/api/moji-kupljeni-proizvodi",  { withCredentials: true })
     .then((res) => {
       this.proizvodi = res.data;
     })
     
     .catch((err) => {
       if (err.response && err.response.status === 403) {
           alert("Ova funkcija je samo za kupce");
         this.errorMessage = "Ne može";
       } else {
         console.log(err);
       }
     });
 },

 methods:{

   dodajOcenuProdavcu(proizvod){
     this.$router.push("/oceni-prodavca/proizvod/?id=" + proizvod.id);
   }

 }, 

};

</script>