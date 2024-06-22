<template>

     <div id="sviMojiProizvodi">
    <h1>Moji Proizvodi</h1>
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
          <th>Prodat</th>
          <th>Kraj aukcije</th>
          <th>Azuriraj</th>

        </tr>
        <tr v-for="proizvod in proizvodi" :key="proizvod.id">
          <td>{{ proizvod.naziv }}</td>
          <td>{{ proizvod.opis }}</td>
          <td>{{ proizvod.slika }}</td>
          <td>{{ proizvod.cena }}</td>
          <td>{{ proizvod.kategorija.naziv }}</td>
          <td>{{ proizvod.tipProdaje }}</td>
          <td>{{ proizvod.datum_objavljivanja }}</td>
          <td>{{ proizvod.prodat ? 'DA' : 'NE' }}</td>
          <td v-if="proizvod.tipProdaje === 'AUKCIJA'">
              <button v-on:click="krajAukcije(proizvod)">Kraj Aukcije</button>
            </td>
            <td v-else></td>
          <td>
            <button v-on:click="azurirajProizvod(proizvod)">Azuriraj </button>
          </td>
        </tr>

      </table>
    </div>

    <br />

  </div>

</template>


<script>
import axios from "axios"
export default {
  name: "MojiProizvodiNaProdajuView",
  data: function () {
    return {
      proizvod: {},
      proizvodi:[],
      uloga:{}
    };
  },

  mounted: function () {
    //primer axios poziva
    axios
      .get("http://localhost:8080/api/moji-proizvodi-na-prodaju",  { withCredentials: true })
      .then((res) => {
        this.proizvodi = res.data;
      })
      
      .catch((err) => {
        if (err.response && err.response.status === 403) {
            alert("Ova funkcija je samo za prodavce");
          this.errorMessage = "Ne može";
        } else {
          console.log(err);
        }
      });
  },

  methods:{
    krajAukcije(proizvod) {
      axios
        .post("http://localhost:8080/api/kraj-aukcije/" + proizvod.id, this.proizvod,  { withCredentials: true })
        .then((res) => {
          console.log(res);
          alert("Uspesno");
          this.$router.push("/moji-proizvodi-na-prodaju");
        })
        .catch((err) => {
           if (err.response && err.response.status === 406) {
            alert("Ova aukcija nema ponude ili je proizvod vec prodat");
          this.errorMessage = "Ne može";
        } else {
            alert("Something went wrong");
          console.log(err);
        }
        });

    },

    azurirajProizvod(proizvod){
        this.$router.push("/azuriraj-proizvod/?id=" + proizvod.id);
    }

  }, 

};

</script>