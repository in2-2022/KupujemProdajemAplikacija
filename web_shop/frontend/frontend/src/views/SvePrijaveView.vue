<template>
  <a type="button" href="/home" class="btnn">Home page</a>
  <br> </br>
  <br> </br>
  <a type="button" href="/" class="btnn"> Welcome page</a>
  <div>
    <div id="svePrijave">
      <h1>Sve prijave</h1>
      <img alt="User" src="../assets/argument1.png"  width="300" 
     height="300" />
     <br> </br>
      <div class="container-prijave">
        <table id="prijave">
          <tr>
            <th>Razlog prijave</th>
            <th>Datum podnošenja prijave</th>
            <th>Id korisnika koji je podneo prijavu</th>
            <th>Id korisnika koji je prijavljen</th>
            <th>Status prijave</th>
            <th>Prihvati/Odbij prijavu</th>
          </tr>
          <tr v-for="prijava in prijave" :key="prijava.id">
            <td>{{ prijava.razlog_prijave }}</td>
            <td>{{ prijava.datum_podnosenja_prijave }}</td>
            <td>{{ prijava.korisnik_koji_je_podneoId }}</td>
            <td>{{ prijava.prijavljeniKorisnikId }}</td>
            <td>{{ prijava.status_prijave }}</td>
            <td v-if="prijava.status_prijave === 'PODNETA'">
              <button @click="prihvatiPrijavu(prijava)">Prihvati</button>
              <button @click="showForm = true; selectedPrijavaId = prijava.id">Odbij</button>
            </td>
            <td v-else></td>
          </tr>
        </table>
      </div>

      <div v-if="showForm" class="odbijPrijavu">
        <h2>Upišite razlog odbijanja</h2>
        <form @submit.prevent="odbijPrijavu">
          <textarea v-model="razlogOdbijanja" placeholder="Unesite razlog odbijanja"></textarea>
          <button type="submit">Odbij</button>
        </form>
      </div>
    </div>
  </div>
</template>

<script>
import axios from "axios";

export default {
  name: "SvePrijaveView",
  data() {
    return {
      prijava:{},
      prijave: [],
      showForm: false,
      selectedPrijavaId: null,
      razlogOdbijanja: ""
    };
  },
  mounted() {
    axios
      .get("http://localhost:8080/api/prijave/sve-prijave", { withCredentials: true })
      .then((res) => {
        this.prijave = res.data;
      })
      .catch((err) => {
        console.log(err);
        alert("Something went wrong!");
      });
  },
  methods: {
    async prihvatiPrijavu(prijava) {
      try {
        await axios.put(`http://localhost:8080/api/prijave/prihvati-prijavu/${prijava.id}`, this.prijava, { withCredentials: true });
        alert("Uspesno ste prihvatili ovu prijavu");
        this.$router.push("/prijave/sve-prijave");
        window.location.reload();
      } catch (err) {
        console.error(err);
       // window.location.reload();
        alert("Something went wrong!");
      }
    },
    async odbijPrijavu() {
      if (!this.razlogOdbijanja) {
        alert("Molimo unesite razlog odbijanja");
        return;
      }
      try {
        await axios.put(`http://localhost:8080/api/prijave/odbij-prijavu/${this.selectedPrijavaId}`, { razlog: this.razlogOdbijanja }, { withCredentials: true });
        alert("Prijava odbijena");
        this.$router.push("/prijave/sve-prijave");
        window.location.reload();
      } catch (err) {
        console.log(err);
        alert("Došlo je do greške prilikom odbijanja prijave!");
      }
    },

  }
};
</script>

<style scoped>
#svePrijave h1 {
  color: #aa5ced;
}

.container-prijave {
  display: flex;
  justify-content: center;
}

#prijave th {
  padding-top: 12px;
  padding-bottom: 12px;
  text-align: left;
  background-color: #aa5ced;
  color: white;
}

#prijave td,
#prijave th {
  border: 1px solid #ddd;
  padding: 8px;
}

#prijave tr:nth-child(even) {
  background-color: #f2f2f2;
}

#prijave tr:hover {
  background-color: #ddd;
}

.odbijPrijavu {
  margin-top: 20px;
}

/*.odbijPrijavu textarea {
  width: 100%;
  height: 100px;
  margin-bottom: 10px;
}

.odbijPrijavu button {
  padding: 8px 16px;
  background-color: #dc3545;
  color: white;
  border: none;
  cursor: pointer;
}  */

.odbijPrijavu button:hover {
  background-color: #ddd;
}
</style>
