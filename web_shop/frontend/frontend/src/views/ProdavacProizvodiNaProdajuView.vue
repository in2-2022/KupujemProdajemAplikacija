<template>
 <div>
   <div id="sviProizvodiKupca">
    <h1>Proizvodi na prodaju</h1>
    <br> </br>
    <br> </br>
    <img alt="User" src="../assets/selling1.png"  width="600" 
     height="300" />
      <br> </br>
    <br> </br>
     <br> </br>
    <br> </br>
    <div class="container-proizvodi">
      <table id="proizvodi">
        <tr>
          <th>Naziv</th>
          <th>Opis</th>
          <th>Slika </th>
          <th>Cena</th>
          <th>Kategorija</th>
          <th>Tip prodaje</th>
          <th>Datum objavljivanja</th>
          <th>Prodat</th>
        </tr>
        <tr v-for="proizvod in proizvodi" :key="proizvod.id">
          <td>{{ proizvod.naziv }}</td>
          <td>{{ proizvod.opis }}</td>
          <td>{{ proizvod.slika }}</td>
          <td>{{ proizvod.cena }}</td>
          <td>{{ proizvod.kategorija.naziv }}</td>
          <td>{{ proizvod.tipProdaje }}</td>
          <td>{{ proizvod.datum_objavljivanja }}</td>
          <td>{{ proizvod.prodat ? 'DA' : 'NE'}}</td>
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
  name: "ProdavacProizvodiNaProdaju",
  data: function () {
    return {
      proizvod: {},
      proizvodi:[],
    };
  },
  mounted: function () {
        axios
        .get("http://localhost:8080/api/korisnici/prodavac/" +this.$route.query.id + "/proizvodi-na-prodaju" , { withCredentials: true })
        .then((res) => {
            this.proizvodi = res.data;
        })
    
        .catch((err) => {
          console.log(err);
          alert("Something went wrong!");
        });

  },
};

</script>


<style>
#sviProizvodiKupca h1 {
  color: #ab0a9b;
}

h3 {
  color: #ab0a9b;
}

.container-proizvodi {
  display: flex;
  justify-content: center;
}  

#proizvodi th {
  padding-top: 12px;
  padding-bottom: 12px;
  text-align: left;
  background-color: #ab0a9b;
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