<template>
  <h1>Login</h1>
  <label for="korisnickoIme">korisnickoIme:</label>
  <input v-model="korisnik.korisnickoIme" /><br />
  <label for="lozinka">Lozinka:</label>
  <input v-model="korisnik.lozinka" /><br />
  <button v-on:click="login()">Login</button>
</template>

<script>
import axios from "axios";
export default {
  name: "Login",
  data: function () {
    return {
      korisnik: {},
    };
  },
  methods: {
    login: function () {
      axios.post("http://localhost:8081/api/korisnici/login", this.korisnik, {
          withCredentials: true,
        })
        .then((res) => {
          console.log("Successful", res);
          //this.$router.push("/home");
        })
        .catch((err) => {
          console.log(err);
          alert("Something went wrong!");
        });
      },
  },
};
</script>