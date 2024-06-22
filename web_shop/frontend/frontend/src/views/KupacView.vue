<template>
  <div>
    <h2 style="text-align: center">Profil kupca</h2>
    <!--div class="card">  -->
      <img alt="User" src="../assets/user.png"  width="300" 
     height="300" />
      <!--h1>{{ employee.firstname }}</h1>
      <h1>{{ employee.lastname }}</h1>
      <p class="title">{{ employee.position }}</p> -->
      <br />
</div>
    <div >
      <table id="kupac">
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
          <th>Kupljeni proizvodi</th>
          <th>Dobijene recenzije</th>
          

        </tr>
        <!--tr v-for="kupac in kupci" :key="kupac.id"> -->
          <td>{{ kupac.ime }}</td>
          <td>{{ kupac.prezime }}</td>
          <td>{{ kupac.korisnicko_ime }}</td>
          <td>{{ kupac.datum_rodjenja }}</td>
          <td>{{ kupac.mail }}</td>
          <td>{{ kupac.br_telefona }}</td>
          <td>{{ kupac.opis }}</td>
          <td>{{ kupac.prosecna_ocena }}</td>
          <td>{{ kupac.uloga }}</td>
          <td>{{ kupac.profilna_slika }}</td>
          <td>{{ kupac.blokiran ? 'DA' : 'NE' }}</td>
          <td>
            <button v-on:click="kupljeniProizvodi(kupac)">Proizvodi</button>
          </td>
          <td>
            <button v-on:click="recenzijeKupac(kupac)">Recenzije</button>
          </td>
        <!--/tr>  -->

      </table>
    </div>
    
  <!--/div>  -->
</template>
<script>
import axios from "axios";
export default {
  name: "KupacView",
  data: function () {
    return {
      kupac: {},
     // proizvodi:[],
    };
  },
  mounted: function () {
    axios
            .get("http://localhost:8080/api/korisnici/prikaz-profila-kupca/" + this.$route.query.id, { withCredentilas: true })
            .then((res) => {
                this.kupac = res.data
            })
            .catch((err) => {
                console.log(err)
            })

   /* fetch("http://localhost:8080/api/korisnici/prikaz-profila-kupca/" + this.$route.query.id, {
      credentials: "include",
    })
      .then((response) => response.json())
      .then((data) => {
        console.log("Success:", data);
        this.kupac = data;
      })
      .catch((error) => {
        console.error("Error:", error);
      });  */
  },

  methods:{
    kupljeniProizvodi:function(kupac){
        this.$router.push("/korisnici/kupljeni-proizvodi/kupac/?id=" + kupac.id); 
    },
    recenzijeKupac:function(kupac){
        this.$router.push("/korisnici/recenzije-od-korisnika/kupac/?id=" + kupac.id); 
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

.container-kupac {
  display: flex;
  justify-content: left;
}  

#kupac th {
  padding-top: 12px;
  padding-bottom: 12px;
  text-align: left;
  background-color: #a34caf;
  color: white;
}

#kupac td,
#kupac th {
  border: 1px solid #ddd;
  padding: 8px;
}

#kupac tr:nth-child(even) {
  background-color: #f2f2f2;
}

#kupac tr:hover {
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
