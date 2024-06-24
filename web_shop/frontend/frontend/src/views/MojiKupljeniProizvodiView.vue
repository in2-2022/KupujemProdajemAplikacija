<template>
   <br> </br>
   <br> </br>

<a type="button" href="/home" class="btnn">Home page</a>
  <br> </br>
  <br> </br>
  <br> </br>

  <a type="button" href="/" class="btnn"> Welcome page</a>
  <br> </br>
  <br> </br>
  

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
         <th>Recenzija prodavca</th>
         <th>Prijava prodavca</th>


       </tr>
       <tr v-for="proizvod in proizvodi" :key="proizvod.id">
         <td>{{ proizvod.naziv }}</td>
         <td>{{ proizvod.opis }}</td>
         <td>{{ proizvod.slika }}</td>
         <td>{{ proizvod.cena }}</td>
         <td>{{ proizvod.kategorija.naziv }}</td>
         <td>{{ proizvod.tipProdaje }}</td>
         <td>{{ proizvod.datum_objavljivanja }}</td>
         
        <td>
        <button v-on:click="dodajOcenuProdavcu(proizvod)"> Oceni prodavca </button>
        </td>

        <td>
        <button v-on:click="recenzijaProdavca(proizvod)"> Recenzija prodavca </button>
        </td>

        <td>
        <button v-on:click="prijavaProdavca(proizvod)"> Prijavi prodavca </button>
      
      </td>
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
      console.log(res.data);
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
   },

   recenzijaProdavca(proizvod){
    console.log(proizvod); 
      
        this.$router.push("/recenzija-prodavca/proizvod/" + proizvod.id + "/prodavac/" + proizvod.prodavac.id);
      
    },

    prijavaProdavca(proizvod){
      this.$router.push("/podnesi-prijavu/prodavac/" + proizvod.prodavac.korisnickoIme);
    }

 }, 

};

</script>