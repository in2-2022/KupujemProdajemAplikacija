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
          .then(response => {
            if (response.ok) {
              return response.json();
            } else {
              throw new Error('Failed to login');
            }
          })
          .then(data => {
            localStorage.setItem('sessionToken', data.token);
            this.redirectToProfile();
          })
          .catch(error => {
            if (error.response && error.response.status === 403) {
            this.loginError = 'Vec ste ulogovani!';
          } else if (error.response && error.response.status === 400) {
            this.loginError = 'Neispravni podaci za logovanje!';
          } else if (error.response && error.response.status === 404) {
            this.loginError = 'Korisnik ne postoji ili je blokiran!';
          } else {
            this.loginError = 'Failed to login. Please try again.';
          }
          console.error(error);
          });
      }
    }
  }
  
  </script>
  <style>
  .login-button {
    background-color: #42b983;
    color: white;
    padding: 10px 20px;
    border: none;
    border-radius: 5px;
    cursor: pointer;
    font-size: 16px;
  }
  
  .login-button:hover {
    background-color: #3ba572;
  }
  
  .login-button:active {
    background-color: #359e67;
  }
  
  .login-button:focus {
    outline: none;
  }
  </style>