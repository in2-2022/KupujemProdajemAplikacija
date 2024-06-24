<template>
  <a type="button" href="/home" class="btnn">Home page</a>
  <br> </br>
  <br> </br>
  <a type="button" href="/" class="btnn"> Welcome page</a>
<div>
   <div id="sveRecenzije">
    <h1>Sve recenzije</h1>
    <br> </br>
    <img alt="User" src="../assets/rating.png"  width="500" 
     height="300" />
      <br> </br>
    <div class="container-recenzije">
      <table id="recenzije">
        <tr>
          <th>Ocena</th>
          <th>Komentar</th>
          <th>Datum recenzije</th>
          <th>Id korisnika koji je dao recenziju</th>
          <th>Id korisnika koji je dobio recenziju</th>
          <th>Izmeni recenziju</th>
          <th>Obriši recenziju</th>
        </tr>
        <tr v-for="recenzija in recenzije ":key="recenzija.id">
          <td>{{ recenzija.ocena }}</td>
          <td>{{ recenzija.komentar }}</td>
          <td>{{ recenzija.datum_recenzije }}</td>
          <td>{{ recenzija.korisnik_koji_je_dao_recenzijuId }}</td>
          <td>{{ recenzija.korisnik_kome_je_data_recenzijaId }}</td>
          <td>
            <button v-on:click="azurirajRecenziju(recenzija)">Izmeni</button>
          </td>
          <td>
            <button v-on:click="obrisiRecenziju(recenzija)">Obriši</button>
          </td>
        </tr>

      </table>
    </div>

    <br> </br>

    <div>

        <form @submit.prevent="azurirajRecenziju">
        <label for="ocena">Ocena:</label>
        <input v-model="selektovanaRecenzija.ocena" readonly/><br />  <br />

        <label for="komentar">Komentar:</label>
        <input v-model="selektovanaRecenzija.komentar" /><br /><br />

        <label for="datum_recenzije">Datum recenzije:</label>
        <input v-model="selektovanaRecenzija.datum_recenzije" readonly/><br /><br />

        <label for="korisnik_koji_je_dao_recenzijuId">Id korisnika koji je dao recenziju:</label>
        <input v-model="selektovanaRecenzija.korisnik_koji_je_dao_recenzijuId" readonly/><br /><br />

        <label for="korisnik_kome_je_data_recenzijaId">Id korisnika koji je dobio recenziju:</label>
        <input v-model="selektovanaRecenzija.korisnik_kome_je_data_recenzijaId" readonly/><br /><br />   

        <button v-on:click="update()">azuriraj recenziju</button> 
            
            </form>

            </div> 

  </div>
  </div>
</template>

<script>
import axios from "axios";
export default {
  name: "SveRecenzijeView",
  data: function () {
    return {
      recenzija: {},
      recenzije:[],
      selektovanaRecenzija: {
            ocena: "",
            komentar: "",
            datum_recenzije: "",
            korisnik_koji_je_dao_recenzijuId: "",
            korisnik_kome_je_data_recenzijaId: ""
        },
    };
  },
  mounted: function () {
        axios
        .get("http://localhost:8080/api/recenzije/sve-recenzije"  , { withCredentials: true })
        .then((res) => {
            this.recenzije= res.data;
        })
    
        .catch((err) => {
          console.log(err);
          alert("Something went wrong!");
        });

  },

  methods:{
        obrisiRecenziju(recenzija){
             console.log("Deleting recenzija with id:", recenzija.id); 
      if (!recenzija.id) {
        console.error("Recenzija ID is missing!");
        return;
      }
      axios
        .delete(`http://localhost:8080/api/recenzije/obrisi-recenziju/${recenzija.id}`, { withCredentials: true })
        .then((res) => {
          alert("Uspesno ste obrisali ovu recenziju");
          this.$router.push("/recenzije/sve-recenzije");
          window.location.reload();
        })
        .catch((err) => {
          console.log(err);
          alert("Something went wrong!");
        });
    },


    azurirajRecenziju(recenzija){
      this.selektovanaRecenzija = {
            id:recenzija.id,
            ocena: recenzija.ocena,
            komentar: recenzija.komentar,
            datum_recenzije: recenzija.datum_recenzije,
            korisnik_koji_je_dao_recenzijuId: recenzija.korisnik_koji_je_dao_recenzijuId,
            korisnik_kome_je_data_recenzijaId: recenzija.korisnik_kome_je_data_recenzijaId
      };
    },

    update(){
      axios
        .put("http://localhost:8080/api/recenzije/azuriraj-recenziju/" + this.selektovanaRecenzija.id, this.selektovanaRecenzija, { withCredentials: true })
        .then((res) => {
          console.log(res);
          alert("Uspesno ste azurirali ovu recenziju");
          this.$router.push("/recenzije/sve-recenzije");
          window.location.reload();
        })
        .catch((err) => {
           if (err.response && err.response.status === 401) {
            alert("Samo administratori mogu menjati recenzije");
        }  else {
            alert("Something went wrong");
          console.log(err);
        }
        });
    },
  },

};

</script>


<style>
#sveRecenzije h1 {
  color: #aa5ced;
}

h3 {
  color: #aa5ced;
}

.container-recenzije {
  display: flex;
  justify-content: center;
}  

#recenzije th {
  padding-top: 12px;
  padding-bottom: 12px;
  text-align: left;
  background-color: #aa5ced;
  color: white;
}

#recenzije td,
#recenzije th {
  border: 1px solid #ddd;
  padding: 8px;
}

#recenzije tr:nth-child(even) {
  background-color: #f2f2f2;
}

#recenzije tr:hover {
  background-color: #ddd;
}

.card {
  box-shadow: 0 4px 8px 0 rgba(0, 0, 0, 0.2);
  max-width: 300px;
  margin: auto;
  text-align: center;
}

.title {
  color: grey;
  font-size: 18px;
}
</style>