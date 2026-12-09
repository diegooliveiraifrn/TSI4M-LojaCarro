
<template>
  <main class="pagina">
    <section class="painel">
      <h1>LojaCarro</h1>
      <h2>Entrar</h2>

      <form @submit.prevent="entrar">
        <input v-model="email" type="email" placeholder="E-mail" required>
        <input v-model="senha" type="password" placeholder="Senha" required>

        <p v-if="erro">{{ erro }}</p>

        <button :disabled="carregando">
          {{ carregando ? 'Entrando...' : 'Entrar' }}
        </button>
      </form>

      <RouterLink to="/cadastro">Criar conta</RouterLink>
      <br>
      <RouterLink to="/">Ver veículos</RouterLink>
    </section>
  </main>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import api from '../services/api'

const router = useRouter()
const email = ref('')
const senha = ref('')
const erro = ref('')
const carregando = ref(false)

async function entrar() {
  carregando.value = true
  erro.value = ''

  try {
    const { data } = await api.post('/login', {
      email: email.value,
      senha: senha.value
    })

    localStorage.setItem('token', data.token)
    localStorage.setItem('usuario', JSON.stringify(data))

    router.push('/')
  } catch {
    erro.value = 'Não foi possível entrar. Confira seus dados.'
  } finally {
    carregando.value = false
  }
}
</script>
