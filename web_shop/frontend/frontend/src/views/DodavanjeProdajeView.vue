<template>
  <label for="naziv">Naziv proizvoda:</label>
  <input v-model="proizvod.naziv" /><br />
  <label for="opis">Opis proizvoda:</label>
  <input v-model="proizvod.opis" /><br />
  <label for="slika">Slika:</label>
  <input v-model="proizvod.slika" /><br />
  <label for="cena">Cena:</label>
  <input v-model="proizvod.cena" /><br />
  <label for="kategorija.naziv"> Kategorija:</label>
  <input v-model="proizvod.kategorija.naziv" /><br /> 
  <label for="tipProdaje">Tip prodaje:</label>
  <input  v-model="proizvod.tipProdaje" /><br />  
  <label for="datum_objavljivanja">Datum objavljivanja:</label>
  <input type="date" v-model="proizvod.datum_objavljivanja" /><br />

  <button v-on:click="dodajProizvod()">dodaj</button>

</template>


<script>
import axios from "axios"
export default {
  name: "DodavanjeProdajeView",
  data: function () {
    return {
      proizvod: { 
        naziv: "",
        opis: "",
        slika: "",
        cena: "",
        kategorija: {
          naziv: ""
        },
        tipProdaje: "",
        datum_objavljivanja: ""
        },
    };
  },

   mounted() {
    this.updateDatumObjavljivanja();
    
  },

 methods: {
   dodajProizvod(){
      axios
        .post("http://localhost:8080/api/dodavanje-proizvoda", this.proizvod, { withCredentials: true })
        .then((res) => {
          console.log(res);
          alert("Uspesno ste dodali novi proizvod za prodaju");
          this.$router.push("/home");
        })
        .catch((err) => {
           if (err.response && err.response.status === 403) {
            alert("Samo prodavci mogu dodati nove proizvode");
          this.errorMessage = "Ne može";
          } if (err.response && err.response.status === 400) {
            alert("Tip prodaje mora biti FIKSNA_CENA ili AUKCIJA");
          this.errorMessage = "Ne može";
          }else{
            alert("Something went wrong");
            console.log(err);
          }});  
      }  ,  

      updateDatumObjavljivanja() {
      this.proizvod.datum_objavljivanja = new Date().toISOString().split('T')[0];
    } 


  /*    dodajProizvod:function(){
      fetch("http://localhost:8080/api/dodavanje-proizvoda", {
         method: "POST",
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
           this.$router.push("/home");
         })
         .catch((err) => {
           console.log("Error : " + err);
           alert(err);
         });         
  }*/
 },
};

</script>