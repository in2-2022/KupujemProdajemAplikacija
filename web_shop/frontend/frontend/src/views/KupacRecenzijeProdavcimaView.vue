<template>
    <br> </br>
    <a type="button" href="/home" class="btnn">Home page</a>
    <br> </br>
    <br> </br>
    <a type="button" href="/" class="btnn"> Welcome page</a>
      
  
       <div id="sveMojerecenzije">
      <h1>Recenzije Date Prodavcima</h1>
      <br> </br>
      <br> </br>
      <br /><br />
      <div class="container-recenzije">
        <table id="recenzije">
          <tr>
            <th>Ocena</th>
            <th>Komentar</th>
            <th>Datum Recenzije</th>
            <th>Prodavac</th>
          </tr>
          <tr v-for="recenzija in recenzije" :key="recenzija.id">
            <td>{{ recenzija.ocena }}</td>
            <td>{{ recenzija.komentar }}</td>
            <td>{{ recenzija.datum_recenzije }}</td>
            <td>{{ recenzija.korisnik_kome_je_data_recenzijaId }}</td>
          </tr>
  
        </table>
      </div>
  
      <br />
  
    </div>
  
  
  
  </template>
  
  
  <script>
  import axios from "axios"
  export default {
    name: "KupacRecenzijeProdavcimaView",

    data: function () {
      return {
        recenzija: {},
        recenzije:[]
      };
    },
  
    mounted:function(){
       axios
        .get("http://localhost:8080/api/kupac-pregled-mojih-recenzija", { withCredentials: true })
        .then((res) => {
          this.recenzije = res.data;
        })
        .catch((err) => {
          console.log(err);
        });
    }
  };
  
  </script>
  
  
  <style>
  #sveMojerecenzije h1 {
    color: #a34caf;
  }
  
  h3 {
    color: #a34caf;
  }
  
  .container-recenzije {
    display: flex;
    justify-content: center;
  }  
  
  #recenzije th {
    padding-top: 12px;
    padding-bottom: 12px;
    text-align: left;
    background-color: #a34caf;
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