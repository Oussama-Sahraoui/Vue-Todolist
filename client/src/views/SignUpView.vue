<template>
  <main class="main">
    <div class="forum">
      <h1>Sign up</h1>

      <div class="input-group">
        <input type="text" v-model="username" placeholder="Username" />
        <input type="password" v-model="password" placeholder="Password" />
      </div>

      <button class="submit-btn " @click="SignUp">Sign up</button>

      <p>
        already registered? <router-link to="/">click here</router-link> to sign in
      </p>
    </div>
    <p class="error-text">{{ error }}</p>
  </main>
</template>



<script>
 export default {
    name:"SignUpView",
    data (){
      return{
        username: '',
        password: '',
        error:''
      }
    },

    methods:{
    async  SignUp(){
      try { 
      const response = await fetch('http://localhost:8080/api/signup',{
       method:'POST',
       headers: { 'Content-Type': 'application/json'},
         credentials: "include",
       body: JSON.stringify({
        user_name:this.username,
        password: this.password
 
       })


      });
      const data =await response.json()
      console.log(data)
        if(data.success){
      this.$router.push('/home');}
      else{
        this.error=data.message;
      }
      }
      catch(err){
        console.error('Connection failed:', err);
      }


      }

    }


  };


</script>


<style lang="less" scoped>
.main {
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  padding: 6rem 1.5rem;
  gap:1rem;
  
  .forum {
  display: flex;
  max-width: 40%;
  flex-direction: column;
  align-items: center;
  gap: 1rem;
  background-color: #d1d5db;
  padding: 1.5rem 6rem;
  border: 1px solid #000000;

  .input-group {
    display: flex;
    flex-direction: column;
    gap: 0.75rem;

    input {
      padding: 0.75rem;
      border: 1px solid #000000;
      border-radius: 0.25rem;
      outline: none;
    }
  }

  .submit-btn {
    border: 1px solid #000000;
    cursor: pointer;
    padding: 0.25rem 0.5rem;
    border-radius: 0.25rem;
    background-color: transparent;
  }
}

  .error-text{
    color:red;
  }
}


</style>
