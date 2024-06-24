<template>
   <br> </br>
    <br> </br>
  
  <label for="ocena">Ocena:</label>
  <input v-model="recenzija.ocena" /> </br>
  <label for="komentar">Komentar:</label>
  <input v-model="recenzija.komentar" /> </br>
  <label for="datum_recenzije">Datum recenzije:</label>
  <input type="date" v-model="recenzija.datum_recenzije" readonly/> </br>

  <br> </br>
  <br> </br>

  <button v-on:click="dodajOcenuKupcu()">oceni kupca</button>
</template>

<script>
import axios from "axios"
export default {
  name: "OceniKupcaView",
  data: function () {
    return {
      recenzija: {
        ocena:"",
        komentar:"",
        datum_recenzije: ""
      },
    };
  },

  mounted() {
    this.updateDatumRecenzije();
  },

  methods:{
    dodajOcenuKupcu:function(){
      axios
        .post("http://localhost:8080/api/proizvod/"+ this.$route.query.id +"/oceni-kupca" , this.recenzija, { withCredentials: true })
        .then((res) => {
          console.log(res);
         // this.recenzija = res.data;
          alert("Uspesno ste ocenili ovog kupca");
          this.$router.push("/moji-proizvodi-na-prodaju");
          //window.location.reload();
        })
        .catch((err) => {
          if (err.response && err.response.status === 400) {
            alert("Ocena mora biti od 1 do 5");
          this.errorMessage = "Ne može";
        }else{
          console.log(err);
          alert("Something went wrong!");
        }
        });  
    },
    updateDatumRecenzije() {
      this.recenzija.datum_recenzije = new Date().toISOString().split('T')[0];
    }
  },
};
</script>
