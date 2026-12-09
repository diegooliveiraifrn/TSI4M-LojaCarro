
import { createRouter, createWebHistory } from 'vue-router'

import VitrineView from '../views/VitrineView.vue'
import LoginView from '../views/LoginView.vue'
import CadastroView from '../views/CadastroView.vue'
import DetalhesView from '../views/DetalhesView.vue'
import AgendamentosView from '../views/AgendamentosView.vue'
import PerfilView from '../views/PerfilView.vue'
import UsuariosView from '../views/UsuariosView.vue'

const routes = [
  {
    path: '/',
    name: 'vitrine',
    component: VitrineView
  },
  {
    path: '/login',
    name: 'login',
    component: LoginView
  },
  {
    path: '/cadastro',
    name: 'cadastro',
    component: CadastroView
  },
  {
    path: '/carros/:id',
    name: 'detalhes',
    component: DetalhesView
  },
  {
    path: '/agendamentos',
    name: 'agendamentos',
    component: AgendamentosView
  },
  {
    path: '/perfil',
    name: 'perfil',
    component: PerfilView
  },
  {
    path: '/usuarios',
    name: 'usuarios',
    component: UsuariosView
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
