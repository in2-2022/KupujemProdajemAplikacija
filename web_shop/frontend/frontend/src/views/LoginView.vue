<template>
    <div>
      <h2>Login</h2>
      <div>
        <input type="text" v-model="korisnik.korisnickoIme" placeholder="Korisnicko ime" />
        <input type="password" v-model="korisnik.lozinka" placeholder="Lozinka" />
        <button @click="login">Login</button>
      </div>
      <!--div v-if="loginError">
        <p>{{ loginError }}</p>
      </div> -->
    </div>
  </template>

<script>
import axios from "axios";
export default {
  name: "LoginView",
  data: function () {
    return {
     korisnik:{}
    };
  },
  methods: {
    login: function () {
      axios
        .post("http://localhost:8080/api/korisnici/login", this.korisnik, {
          withCredentials: true,
        })
        .then((res) => {
          console.log(res);
          this.$router.push("/home");             //ovde treba da navigira na prikaz funkcionalnosti prijavljenog korisnika
        })
        .catch((err) => {
          console.log(err);
          alert("Something went wrong!");
        });

      // fetch("http://localhost:8081/api/login", {
      //   method: "POST",
      //   credentials: "include",
      //   headers: {
      //     Accept: "application/json",
      //     "Content-type": "application/json",
      //   },
      //   body: JSON.stringify(this.employee),
      // })
      //   .then((response) => response.json)
      //   .then((data) => {
      //     console.log("Success : " + data);
      //     this.$router.push("/employees");
      //   })
      //   .catch((err) => {
      //     console.log("Error : " + err);
      //     alert(err);
      //   });
    },
  },
};
</script>