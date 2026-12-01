<template>
  <div class="todo-card">
    <span>{{ text }}</span>
    <button @click="$emit('delete', index)">Delete</button>
  </div>
</template>

<script>
export default {
  name: 'TodoItem',

  props: {
    text: {
      type: String,
      required: true
    },
    index: {
      type: Number,
      required: true
    }
  }
};
</script>