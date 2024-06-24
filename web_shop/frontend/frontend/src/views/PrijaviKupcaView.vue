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

  <button v-on:click="prijaviKupca()">prijavi kupca</button>
</template>

<script>
import axios from "axios"
export default {
  name: "PrijaviKupcaView",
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
    prijaviKupca:function(){
        const korisnickoImeKupca = this.$route.params.proizvodKorisnickoIme;
      axios
        .post("http://localhost:8080/api/podnesi-prijavu/kupac/"+ korisnickoImeKupca , this.prijavaProfila, { withCredentials: true })
        .then((res) => {
          console.log(res);
         // this.prijavaProfila = res.data;
          alert("Uspesno ste prijavili ovog kupca");
          this.$router.push("/moji-proizvodi-na-prodaju");
          //window.location.reload();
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
