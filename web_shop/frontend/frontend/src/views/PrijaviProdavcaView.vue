<template>
    <img alt="Slika" src="../assets/argument.png"  width="300" 
     height="300" />
      <br> </br>
    <br> </br>
     <br> </br>
    <br> </br>
  <label for="razlog_prijave">Razlog prijave:</label>
  <input v-model="prijavaProfila.razlog_prijave" /> </br>
  <label for="datum_podnosenja_prijave">Datum prijave:</label>
  <input type="date" v-model="prijavaProfila.datum_podnosenja_prijave" readonly/> </br>

  <br> </br>
  <br> </br>

  <button v-on:click="prijaviProdavca()">prijavi prodavca</button>
</template>

<script>
import axios from "axios"
export default {
  name: "PrijaviProdavcaView",
  data: function () {
    return {
      prijavaProfila: {
        razlog_prijave:"",
        datum_podnosenja_prijave: ""
      },
    };
  },

  mounted() {
    this.updateDatumPrijave();
  },

  methods:{
    prijaviProdavca:function(){
        const korisnickoImeProdavca = this.$route.params.proizvodKorisnickoIme;
      axios
        .post("http://localhost:8080/api/podnesi-prijavu-prodavac/"+ korisnickoImeProdavca , this.prijavaProfila, { withCredentials: true })
        .then((res) => {
          console.log(res);
          alert("Uspesno ste prijavili ovog prodavca");
          this.$router.push("/moji-kupljeni-proizvodi");
      
        })
        .catch((err) => {
          console.log(err);
          alert("Something went wrong!");
        });  
    },
    updateDatumPrijave() {
      this.prijavaProfila.datum_podnosenja_prijave = new Date().toISOString().split('T')[0]
    }
  },
};
</script>
