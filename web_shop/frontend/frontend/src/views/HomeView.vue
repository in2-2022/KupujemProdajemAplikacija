
<template>
  <h1>Welcome</h1>

  <a type="button" href="/korisnici" class="btn">Korisnicke funkcije</a>
  <button v-on:click="dodajProizvod">Postavi prodaju</button>
</template>

<script>
export default {
  name: "HomeView",

  methods:{
  dodajProizvod: function () {
      this.$router.push("/dodavanje-proizvoda");
    }
},
};
</script>







<!--template>
  <h1>Welcome</h1>

  <a type="button" href="http://localhost:8080/api/korisnici/azuriranje-profila" class="btn">Azuriraj profil</a> 
  <a type="button" href="/azuriranjeProfila" class="btn">Azuriraj Profil</a>  
  <button v-on:click="azuriraj">Azuriraj Profil</button>   
</template>

<script>
export default {
  name: "HomeView",  

methods:{
  azuriraj: function () {
      this.$router.push("/azuriraj");
    }
},    
};
</script>   -->