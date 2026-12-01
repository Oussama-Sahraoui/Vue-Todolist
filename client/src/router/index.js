import Vue from 'vue';
import VueRouter from 'vue-router';

// Import your layout and views here using the @/ alias
import MainLayout from '@/layouts/MainLayout.vue';
import LoginView from '@/views/LoginView.vue';
import SignUpView from '@/views/SignUpView.vue';
import HomeView from '@/views/HomeView.vue';

Vue.use(VueRouter);

const routes = [
  {
    path: '/',
    component: MainLayout,
    children: [
      {
        path: '', // Default child path (like React's index prop)
        name: 'LoginRoute',
        component: LoginView
      },
      {
        path: 'sign-up',
        name: 'SignUpRoute',
        component: SignUpView
      },
      {
        path: 'home',
        name: 'HomeRoute',
        component: HomeView 
      },
      {
        path: '*', // Catch-all 404 route in Vue Router 3
        name: 'NotFound',
        component: { render: (h) => h('div', '404 Placeholder') }
      }
    ]
  }
];

const router = new VueRouter({
  mode: 'history',
  base: process.env.BASE_URL,
  routes
});

export default router;