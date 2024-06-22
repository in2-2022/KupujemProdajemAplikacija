<template>
  <div>
    <h2 style="text-align: center">Profil prodavca</h2>
    <!--div class="card">  -->
      <img alt="User" src="../assets/user.png"  width="300" 
     height="300" />
      <!--h1>{{ employee.firstname }}</h1>
      <h1>{{ employee.lastname }}</h1>
      <p class="title">{{ employee.position }}</p> -->
      <br />
</div>
    <div >
      <table id="prodavac">
        <tr>
          <th>Ime</th>
          <th>Prezime</th>
          <th>Korisnicko Ime</th>
          <th>Datum rodjenja</th>
          <th>Email</th>
          <th>Broj telefona</th>
          <th>Opis profila</th>
          <th>Prosecna ocena</th>
          <th>Uloga</th>
          <th>Profilna slika</th>
          <th>Blokiran</th>
          <th>Proizvodi na prodaju</th>
          <th>Dobijene recenzije</th>
          

        </tr>
        <!--tr v-for="prodavac in kupci" :key="prodavac.id"> -->
          <td>{{ prodavac.ime }}</td>
          <td>{{ prodavac.prezime }}</td>
          <td>{{ prodavac.korisnicko_ime }}</td>
          <td>{{ prodavac.datum_rodjenja }}</td>
          <td>{{ prodavac.mail }}</td>
          <td>{{ prodavac.br_telefona }}</td>
          <td>{{ prodavac.opis }}</td>
          <td>{{ prodavac.prosecna_ocena }}</td>
          <td>{{ prodavac.uloga }}</td>
          <td>{{ prodavac.profilna_slika }}</td>
          <td>{{ prodavac.blokiran ? 'DA' : 'NE' }}</td>
          <td>
            <button v-on:click="proizvodiNaProdaju(prodavac)">Proizvodi</button>
          </td>
          <td>
            <button v-on:click="recenzijeProdavac(prodavac)">Recenzije</button>
          </td>
        <!--/tr>  -->

      </table>
    </div>
    
  <!--/div>  -->
</template>
<script>
import axios from "axios";
export default {
  name: "ProdavacView",
  data: function () {
    return {
      prodavac: {},
      //proizvodi:[],
    };
  },
  mounted: function () {
    axios
            .get("http://localhost:8080/api/korisnici/prikaz-profila-prodavca/" + this.$route.query.id, { withCredentilas: true })
            .then((res) => {
                this.prodavac = res.data
            })
            .catch((err) => {
                console.log(err)
            })
  },

  methods:{
    proizvodiNaProdaju:function(prodavac){
        this.$router.push("/korisnici/proizvodi-na-prodaju/prodavac/?id=" + prodavac.id); 
    },
    recenzijeProdavac:function(prodavac){
        this.$router.push("/korisnici/recenzije-od-korisnika/prodavac/?id=" + prodavac.id); 
    }
  },
};
</script>


<style>
h1 {
  color: #9b4caf;
}

h3 {
  color: #9b4caf;
}

.container-prodavac {
  display: flex;
  justify-content: left;
}  

#prodavac th {
  padding-top: 12px;
  padding-bottom: 12px;
  text-align: left;
  background-color: #a34caf;
  color: white;
}

#prodavac td,
#prodavac th {
  border: 1px solid #ddd;
  padding: 8px;
}

#prodavac tr:nth-child(even) {
  background-color: #f2f2f2;
}

#prodavac tr:hover {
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
