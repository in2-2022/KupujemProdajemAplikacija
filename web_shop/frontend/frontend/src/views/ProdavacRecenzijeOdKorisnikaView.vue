<template>
 <div>
   <div id="sverecenzijeProdavca">
    <h1>Dobijene recenzije</h1>
    <br> </br>
    <br> </br>
    <img alt="User" src="../assets/rating.png"  width="500" 
     height="300" />
      <br> </br>
    <br> </br>
     <br> </br>
    <br> </br>
    <div class="container-recenzije">
      <table id="recenzije">
        <tr>
          <th>Ocena</th>
          <th>Komentar</th>
          <th>Datum recenzije</th>
          <th>Id korisnika koji je dao recenziju</th>
        </tr>
        <tr v-for="recenzija in recenzije ":key="recenzija.id">
          <td>{{ recenzija.ocena }}</td>
          <td>{{ recenzija.komentar }}</td>
          <td>{{ recenzija.datum_recenzije }}</td>
          <td>{{ recenzija.korisnik_koji_je_dao_recenzijuId }}</td>
        </tr>

      </table>
    </div>

    <br />

  </div>
  </div>

</template>


<script>
import axios from "axios";
export default {
  name: "ProdavacRecenzijeOdKorisnikaView",
  data: function () {
    return {
      recenzija: {},
      recenzije:[],
    };
  },
  mounted: function () {
        axios
        .get("http://localhost:8080/api/korisnici/prodavac-recenzije-od-korisnika/" +this.$route.query.id , { withCredentials: true })
        .then((res) => {
            this.recenzije= res.data;
        })
    
        .catch((err) => {
          console.log(err);
          alert("Something went wrong!");
        });

  },
};

</script>


<style>
#sverecenzijeProdavca h1 {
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