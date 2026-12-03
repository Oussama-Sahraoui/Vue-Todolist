<template>
  <main class="main">
    <div class="input-area">
      <input class="input" type="text" placeholder="Type here to search todos"/>
      <button class="button">Add group</button>
    </div>
    <div class="group-container">
    <!-- Groups would show up here dynamically from the data we fetch, thus we need an on-load hook -->
    </div>
  </main>
</template>

<script>
//import TodoItemComponent from '@/components/TodoItemComponent.vue';
// import TodoGroupComponent from '@/components/TodoGroupComponent.vue';
export default {
  name: 'HomeView',
  components: {
   // TodoItemComponent,
   // TodoGroupComponent
  },
  data() {
    return {
      input: '',
      todoList: []
    };
  },
   mounted() {
    this.FetchGroups();
  },
  methods: {
  /*async FetchGroups(){
       const response = await fetch("http://localhost:8080/api/fetchgroups",{
        method:'POST',
        headers:{'Content-Type': 'application/json'},
        body: JSON.stringify({
          //username that is stored in a cookie token? because we use the username to know
          //who's groups to fetch. Though I haven't done JWT session tokens in the backend yet
          //thus I can't do anything atm but leave this half filled code
        })
      })  


      } */
    }
 
  }

</script>

<style scoped>
.main{
  width:100vw;

  padding:1rem;
}
.input-area{
  width:100%;
  
  padding: 1rem;
  display:flex;
  justify-content: space-between;
  align-items: center;
   gap: 0.5rem;
    .input{
     padding:1rem;
     flex:auto;
     min-width: 0;

  }

  .button{
    padding:1rem;
  }
 
}

.group-container{
  color:white;
}

</style>