<template>
    <button v-on:click="azuriranjeProfila()">Azuriraj profil</button>

</template>

<script>
import axios from "axios"
export default {
  name: "KorisniciView",
  data: function () {
    return {
      korisnik: {},
    };
  },
  methods: {
    azuriranjeProfila(){
        this.$router.push("/korisnici/azuriranje-profila");
    }
  },
};


</script>