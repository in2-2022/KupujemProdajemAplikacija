<template>
  <div>
    <div id="sviProizvodi">
      <h1>Proizvodi na prodaju</h1>
      <br />
      <br />
      <img alt="Shop" src="../assets/shop.png" width="500" height="300" />
      <br />
      <br />
      <br />
      <br />
      <br />
      <div class="container-proizvodi">
        <table id="proizvodi">
          <tr>
            <!--<th> ID</th>-->
            <th>Naziv</th>
            <th>Opis</th>
            <th>About</th>
          </tr>
          <tr v-for="proizvod in proizvodi" :key="proizvod.id">
            <!--<td> {{ proizvod.id }}</td>-->
            <td>{{ proizvod.naziv }}</td>
            <td>{{ proizvod.opis }}</td>
            <td>
              <button class="btnSeeMore" v-on:click="seeMore(proizvod)">
                Detaljan prikaz
              </button>
            </td>
          </tr>
        </table>
      </div>
      <br />
      <div class="pagination-controls">
        <button :disabled="currentPage === 0" @click="prevPage">Previous</button>
        <button :disabled="!hasMorePages" @click="nextPage">Next</button>
    
      </div>
      <br />
      <br />
      <br />

    </div>
  </div>
</template>

<script>
import axios from "axios";
export default {
  name: "PregledSvihProizvodaView",
  data: function () {
    return {
      proizvod: {},
      proizvodi: [],
      currentPage: 0,
      pageSize: 2,
      hasMorePages: true,
    };
  },
  mounted: function () {
    this.fetchProducts();
  },
  methods: {
    fetchProducts() {
      axios
        .get(`http://localhost:8080/api/proizvod/${this.currentPage}`, {
          params: { pagesize: this.pageSize },
          withCredentials: true,
        })
        .then((res) => {
          this.proizvodi = res.data;
          this.hasMorePages = res.data.length === this.pageSize;
        })
        .catch((err) => {
          console.log(err);
          alert("Something went wrong!");
        });
    },
    seeMore(proizvod) {
      this.$router.push("/proizvodi/proizvodId?id=" + proizvod.id);
    },
    nextPage() {
      if (this.hasMorePages) {
        this.currentPage++;
        this.fetchProducts();
      }
    },
    prevPage() {
      if (this.currentPage > 0) {
        this.currentPage--;
        this.fetchProducts();
      }
    },
  },
};
</script>

<style>
#ProizvodiNaProdaju h1 {
  color: #aa5ced;
}

h3 {
  color: #aa5ced;
}

.container-proizvodi {
  display: flex;
  justify-content: center;
}

#proizvodi th {
  padding-top: 12px;
  padding-bottom: 12px;
  text-align: left;
  background-color: #aa5ced;
  color: white;
}

#proizvodi td,
#proizvodi th {
  border: 1px solid #ddd;
  padding: 8px;
}

#recenzije tr:nth-child(even) {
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

.pagination-controls {
  display: flex;
  justify-content: center;
  margin-top: 20px;
}

.pagination-controls button {
  margin: 0 5px;
  padding: 10px 20px;
  background-color: #aa5ced;
  color: white;
  border: none;
  cursor: pointer;
}

.pagination-controls button:disabled {
  background-color: #ddd;
  cursor: not-allowed;
}
</style>









