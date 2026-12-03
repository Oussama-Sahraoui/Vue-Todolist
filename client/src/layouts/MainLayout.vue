<template>
  <main>
    <header class="header " >
        <h1>Vue Todo App</h1>
        <button class="button">Sign in</button>
    </header>
    <router-view />
  </main>
</template>

<script>
export default {
  name: 'MainLayout'
};
</script>

<style lang="scss" scoped>
  .header{
  display:flex;
  align-items: center;
  justify-content:space-between;
  gap:0.5rem;
  padding: 1rem;
  background: indigo;
  width:100%;
  color:white;
  }
  .button{
    padding:0.5rem;

  }

</style>