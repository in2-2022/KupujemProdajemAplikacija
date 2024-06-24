<template>
    <h1>WELCOME</h1>
      <img alt="User" src="../assets/shopping-cart1.png" width="350" height="300" />
    
     <br> </br>
  
    <button class="btn-custom" v-on:click="login"> Login </button>
    <!--<a type="button" href="/login" class="btn"> Login </a>-->
    <br> </br>
    <br> </br>
    <button class="btn-custom" v-on:click="registracija"> Registracija </button>
    <br> </br>
    <br> </br>
    <button class="btn-custom" v-on:click="pregledSvihProizvoda"> Pregled svih proizvoda </button>
    <br> </br>
    <br> </br>
    <button class="btn-custom" v-on:click="pretragaKategorija"> Pregled i pretraga kategorija </button>
    <br> </br>
    <br> </br>
    <button class="btn-custom" v-on:click="pretragaIFiltriranje"> Pretraga i filtriranje proizvoda </button>
    <br> </br>
    <br> </br>
    <a v-if="korisnik && korisnik.uloga" class="home-link" href="/home" >Home page</a>
    <!--<button v-on:click="logout">Log out</button>-->
    <br> </br>
    <br> </br>
  </template>
  
  <script>
  import axios from "axios";
  export default {
    name: "PocetnaStranicaView",

    data: function () {
    return {
      korisnik: {},
    };
  },

  mounted() {
      this.prijavljeniKorisnik();
    },
  
    methods:{

      prijavljeniKorisnik:function(){
       axios
        .get("http://localhost:8080/api/korisnici/prijavljeni-korisnik", { withCredentials: true })
        .then((res) => {
          this.korisnik = res.data;
        })
        .catch((err) => {
          console.log(err);
        });
    },
    
    login: function () {
        this.$router.push("/login");
      },
    
    registracija: function () {
        this.$router.push("/registracija");
    },
    
    pregledSvihProizvoda: function () {
        this.$router.push("/pregled-svih-proizvoda");
    },
    pretragaKategorija: function () {
        this.$router.push("/pretraga-svih-kategorija");
    },

    pretragaIFiltriranje: function () {
        this.$router.push("/pretraga-filtriranje");
    }
   
    


  
      /*logout:function(){
        axios
          .post("http://localhost:8080/api/korisnici/logout", {}, { withCredentials: true })
          .then((res) => {
            console.log(res);
            this.$router.push("/");
          })
          .catch((err) => {
            console.log(err);
            alert("Something went wrong!");
          });
      }*/
  },
  };
  </script>

  <style >



/*button {
  margin-top: 10px;
}  */



@import url('https://fonts.googleapis.com/css2?family=Roboto:wght@400;700&display=swap');

.container {
  max-width: 600px;
  font-family: 'Roboto', Arial, sans-serif;
}

h1 {
  font-weight: 700;
  margin-bottom: 20px;
}

.button-container {
  display: flex;
  flex-direction: column;
  align-items: center;
}

.btn-custom {
  width: 50%;
  padding: 8px;
  margin: 8px 0;
  font-size: 16px;
  font-weight: 400;
  color: #fff;
  background-color: #db60d7; 
  border: none;
  border-radius: 5px;
  transition: background-color 0.3s ease;
  text-transform: uppercase;
}

.btn-custom:hover {
  background-color: #c95591; 
}

.btn-custom:focus {
  outline: none;
}

a.btn-custom {
  text-decoration: none;
  color: #fff;
  display: inline-block;
}


.home-link {
  color: #bf62de;
  text-decoration: none;
  margin: 8px 0;
  font-size: 16px;
  font-weight: 400;
  transition: background-color 0.3s ease;
}

.home-link:hover {
  background-color: #c95591; /* Pink color */
  border-radius: 5px;
  padding: 8px;
}
</style>