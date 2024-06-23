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
          <th>Oceni kupca</th>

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
          <td v-if="proizvod.prodat === true">
            <button v-on:click="dodajOcenuKupcu(proizvod)">Oceni kupca </button>
          </td>
          <td v-else></td>
        </tr>

      </table>

        <br> </br>
        <br> </br>
        <br> </br>

      <form @submit.prevent="azurirajProizvod">
        <label for="naziv">Naziv:</label>
        <input v-model="selektovaniProizvod.naziv" /><br />  <br />

        <label for="opis">Opis:</label>
        <input v-model="selektovaniProizvod.opis" /><br /><br />

        <label for="slika">Slika:</label>
        <input v-model="selektovaniProizvod.slika" /><br /><br />

        <label for="cena">Cena:</label>
        <input v-model="selektovaniProizvod.cena" /><br /><br />

        <label for="kategorija.naziv">Kategorija:</label>
        <input v-model="selektovaniProizvod.kategorija.naziv" readonly/><br /><br />

      
        <label for="tipProdaje">Tip prodaje:</label>
        <input  v-model="selektovaniProizvod.tipProdaje" /><br /> <br />

        <label for="datum_objavljivanja">Datum objavljivanja:</label>
        <input type="date" v-model="selektovaniProizvod.datum_objavljivanja" readonly /><br />  <br />

        <label for="prodat">Prodat:</label>
        <input type="bool" v-model="selektovaniProizvod.prodat" readonly /><br /> <br />    

        <button v-on:click="update()">azuriraj proizvod</button> 
            
            </form> 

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
     /* proizvod: { naziv: "",
            opis: "",
            slika: "",
            cena: "",
            kategorija: {
                id:"",
                naziv: ""
            },
            tipProdaje: "",
            datum_objavljivanja: ""  ,
            prodat: ""},  */
      proizvodi:[],
      selektovaniProizvod:{ 
        naziv: "",
            opis: "",
            slika: "",
            cena: "",
            kategorija: {
                id:"",
                naziv: ""
            },
            tipProdaje: "",
            datum_objavljivanja: ""  ,
            prodat: ""}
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
      this.selektovaniProizvod = {
        id: proizvod.id,
        naziv: proizvod.naziv,
        opis: proizvod.opis,
        slika: proizvod.slika,
        cena: proizvod.cena,
        kategorija: {
          id: proizvod.kategorija?.id || "",
          naziv: proizvod.kategorija?.naziv || ""
        },
        tipProdaje: proizvod.tipProdaje,
        datum_objavljivanja: proizvod.datum_objavljivanja,
        prodat: proizvod.prodat
      };
    },

    update(){
      axios
        .put("http://localhost:8080/api/azuriraj-proizvod/" + this.selektovaniProizvod.id, this.selektovaniProizvod, { withCredentials: true })
        .then((res) => {
          console.log(res);
          this.$router.push("/moji-proizvodi-na-prodaju");
        })
        .catch((err) => {
           if (err.response && err.response.status === 406) {
            alert("Ova aukcija ima ponude, ne mozete azurirati proizvod");
          this.errorMessage = "Ne može";
        } else if(err.response && err.response.status === 400){
            alert("Tip prodaje mora biti FIKSNA_CENA ili AUKCIJA");
          }  else {
            alert("Something went wrong");
          console.log(err);
        }
        });
    },
    dodajOcenuKupcu(proizvod){
      this.$router.push("/oceni-kupca/proizvod/?id=" +proizvod.id);
    }

  }, 

};

</script>