<template>
<a type="button" href="/home" class="btnn">Home page</a>
  <br> </br>
  <br> </br>
  <a type="button" href="/" class="btnn"> Welcome page</a>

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
          <th>Kupac</th>
          <th>Kraj aukcije</th>
          <th>Azuriraj</th>
          <th>Oceni kupca</th>
          <th>Recenzija kupca</th>
          <th>Prijavi kupca</th>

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
          <td>{{ proizvod.kupac ? proizvod.kupac.korisnickoIme : ''  }}</td>
          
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
          <td v-if="proizvod.prodat === true">
            <button v-on:click="pregledRecenzijaKupca(proizvod)">Recenzija kupca </button>
          </td>
          <td v-else></td>
          <td v-if="proizvod.prodat === true">
            <button v-on:click="prijaviKupca(proizvod)">Prijavi kupca </button>
          </td>
          <td v-else></td>
        </tr>

      </table>
      </div>

        <br> </br>
        <br> </br>
        <br> </br>

        <div>
        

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

    </div>

    <br />

  <!--/div>  -->

  <br> </br>
  


</template>


<script>
import axios from "axios"
export default {
  name: "MojiProizvodiNaProdajuView",
  data: function () {
    return {    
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
            prodat: ""
      },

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
          window.location.reload();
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
          alert("Uspesno ste azurirali ovaj proizvod");
          this.$router.push("/moji-proizvodi-na-prodaju");
          window.location.reload();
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
    },

    pregledRecenzijaKupca(proizvod){
      this.$router.push("/recenzija-kupca/proizvod/" +proizvod.id  +"/kupac/" + proizvod.kupac.id);
    },

    prijaviKupca(proizvod){
      this.$router.push("/podnesi-prijavu/kupac/" + proizvod.kupac.korisnickoIme);
    }

  }, 

};

</script>



<style scoped>
#sviMojiProizvodi h1 {
  color: #5d237a;
}

h3 {
  color: #5d237a;
}

.container-proizvodi {
  display: flex;
  flex-direction: column;
  align-items: flex-start;
}

#proizvodi {
  width: 100%;
  border-collapse: collapse;
}

#proizvodi th {
  padding-top: 12px;
  padding-bottom: 12px;
  text-align: left;
  background-color: #5d237a;
  color: white;
}

#proizvodi td,
#proizvodi th {
  border: 1px solid #ddd;
  padding: 8px;
}

#proizvodi tr:nth-child(even) {
  background-color: #f2f2f2;
}

#proizvodi tr:hover {
  background-color: #ddd;
}
</style>