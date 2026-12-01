<template>
  <main class="main">
    <div class="forum">
      <h1>Sign up</h1>

      <div class="input-group">
        <input type="text" v-model="username" placeholder="Username" />
        <input type="password" v-model="password" placeholder="Password" />
      </div>

      <button class="submit-btn " @click="submitLogin">Sign up</button>

      <p>
        already registered? <router-link to="/">click here</router-link> to sign in
      </p>
    </div>
  </main>
</template>



<script>
 export default {
    name:"SignUpView"
};


</script>


<style lang="less" scoped>
.main {
  display: flex;
  justify-content: center;
  padding: 6rem 1.5rem;
}

.forum {
  display: flex;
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
</style>
