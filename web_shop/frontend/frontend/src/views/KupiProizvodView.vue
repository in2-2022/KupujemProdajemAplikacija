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
   <h1>Proizvodi na Prodaju</h1>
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
         <th>Kupi proizvod</th>
          <th>Daj ponudu</th>
        
       </tr>
       <tr v-for="proizvod in proizvodi" :key="proizvod.id">
         <td>{{ proizvod.naziv }}</td>
         <td>{{ proizvod.opis }}</td>
         <td>{{ proizvod.slika }}</td>
         <td>{{ proizvod.cena }}</td>
         <td>{{ proizvod.kategorija.naziv }}</td>
         <td>{{ proizvod.tipProdaje }}</td>

         <td v-if="proizvod.tipProdaje === 'FIKSNA_CENA'">
              <button v-on:click="kupiProizvod(proizvod)"> Kupi proizvod </button>
            </td>
        <td v-else></td>

        <td v-if="proizvod.tipProdaje === 'AUKCIJA'">
              <button v-on:click="dajPonudu(proizvod)"> Daj ponudu </button>
            </td>
        <td v-else></td>
  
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
 name: "KupiProizvodView",
 data: function () {
   return {
     proizvodi:[],

   };
 },

 mounted: function () {
   axios
     .get("http://localhost:8080/api/neprodatiProizvodi",  { withCredentials: true })
     .then((res) => {
        this.proizvodi = res.data;
     })
     .catch((err) => {
             console.log(err);
             alert("Something went wrong!");
       });
      
    
 },

 methods:{

    kupiProizvod(proizvod) {
      axios
        .post("http://localhost:8080/api/korisnici/kupovina-proizvoda-fiksna/" + proizvod.id, this.proizvod,  { withCredentials: true })
        .then((res) => {
          console.log(res);
          alert("Uspesno");
          this.$router.push("/moji-kupljeni-proizvodi");
        })
        .catch((err) => {
         alert("Something went wrong");
          console.log(err);
        
        });

    },
    
    dajPonudu(proizvod){
      this.$router.push("/daj-ponudu/proizvod?id=" + proizvod.id);
    }

 }, 

};

</script>