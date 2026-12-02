<template>
  <main>
    <input type="text" v-model="input" placeholder="Type your todo here" />
    <button @click="CreateTodo">Create</button>

    <div class="todo-grid">
      <TodoItemComponent
        v-for="(todo, index) in todoList"
        :key="index"
        :text="todo"
        :index="index"
        @delete="deleteTodo"
      />
    </div>
    <button @click="ApiTest">API test</button>
  </main>
</template>

<script>
import TodoItemComponent from '@/components/TodoItemComponent.vue';

export default {
  name: 'HomeView',
  components: {
    TodoItemComponent
  },
  data() {
    return {
      input: '',
      todoList: []
    };
  },
  methods: {
    CreateTodo() {
      if (!this.input.trim()) return;
      this.todoList.push(this.input);
      this.input = '';
    },
    deleteTodo(index) {
      this.todoList.splice(index, 1);
    },
  async ApiTest (){
       try {
    const response = await fetch('http://localhost:8080/api/users');
    const text = await response.text();
    console.log('Backend says:', text);
  } catch (err) {
    console.error('Connection failed:', err);
  }
    }
  }
};
</script>