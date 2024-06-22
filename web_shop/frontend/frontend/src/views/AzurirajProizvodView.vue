<template>
  <label for="naziv">Naziv:</label>
  <input v-model="proizvod.naziv" /><br />  

  <label for="opis">Opis:</label>
  <input v-model="proizvod.opis" /><br />

  <label for="slika">Slika:</label>
  <input v-model="proizvod.slika" /><br />

  <label for="cena">Cena:</label>
  <input v-model="proizvod.cena" /><br />

  <label for="kategorija.naziv">Kategorija:</label>
  <input v-model="proizvod.kategorija.naziv" /><br />

 
  <label for="tipProdaje">Tip prodaje:</label>
  <input  v-model="proizvod.tipProdaje" /><br />



  <!--label for="datum_objavljivanja">Datum objavljivanja:</label>
  <input v-model="proizvod.datum_objavljivanja" /><br />  

  <label for="prodat">Prodat:</label>
  <input v-model="proizvod.prodat" /><br />   probaj ove da budu read only, skontaj kako da se automatski popune forms -->   

  <button v-on:click="azurirajProizvod()">Azuriraj</button>  
</template>  


<script>
import axios from "axios"
export default {
  name: "AzurirajProizvodView",
  data: function () {
    return {
       proizvod: { 
           naziv: proizvod.naziv,
            opis: "",
            slika: "",
            cena: "",
            kategorija: {
                id:"",
                naziv: ""
            },
            tipProdaje: "",
            //datum_objavljivanja: ""  ,
           // prodat: ""  
        },
    };
  },
  methods: { 
  /*  azurirajProizvod(){
      axios
        .put("http://localhost:8080/api/azuriraj-proizvod/"+ this.$route.query.id, { withCredentials: true })
        .then((res) => {
          console.log(res);
          this.$router.push("/moji-proizvodi-na-prodaju");
        })
        .catch((err) => {
          console.log(err);
          alert("Something went wrong!");
        });  
      }     */     
azurirajProizvod:function(){
      fetch("http://localhost:8080/api/azuriraj-proizvod/" + this.$route.query.id, {
         method: "PUT",
         credentials: 'include',
         headers: {
           Accept: "application/json",
           "Content-type": "application/json",
         },
         body: JSON.stringify(this.proizvod),  
       })
       
         .then((response) => response.json)
         .then((data) => {
           console.log("Success : " + data);
           this.$router.push("/moji-proizvodi-na-prodaju");
         })
         .catch((err) => {
           console.log("Error : " + err);
           alert(err);
         });    
}       
  },
};
</script> 