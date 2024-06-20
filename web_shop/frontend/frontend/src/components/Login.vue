<template>
    <div>
      <h2>Login</h2>
      <div>
        <input type="text" v-model="username" placeholder="Username" />
        <input type="password" v-model="password" placeholder="Password" />
        <button @click="login">Login</button>
      </div>
      <div v-if="loginError">
        <p>{{ loginError }}</p>
      </div>
    </div>
  </template>
  
  <script>
  import axios from "axios";
  export default {
  
    data() {
      return {
        username: '',
        password: '',
        loginError: ''
      };
    },
    methods: {
      login() {
        const loginDto = {
          korisnickoIme: this.username,
          lozinka: this.password
        };

        axios.post('http://localhost:8081/api/korisnici/login', loginDto, { withCredentials: true })
  
        fetch('http://localhost:8081/api/korisnici/login', {
          method: 'POST',
          headers: {
            'Content-Type': 'application/json'
          },
          body: JSON.stringify(loginDto),
          credentials: 'include'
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