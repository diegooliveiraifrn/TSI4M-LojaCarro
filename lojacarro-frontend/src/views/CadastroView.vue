
<template>
  <main class="pagina">
    <section class="painel">
      <h1>LojaCarro</h1>
      <h2>Criar conta</h2>

      <form @submit.prevent="cadastrar">
        <input v-model="nome" placeholder="Nome completo" required>
        <input v-model="email" type="email" placeholder="E-mail" required>
        <input
          v-model="senha"
          type="password"
          placeholder="Senha"
          required
          minlength="6"
        >

        <p v-if="mensagem">{{ mensagem }}</p>

        <button :disabled="carregando">
          {{ carregando ? 'Cadastrando...' : 'Cadastrar' }}
        </button>
      </form>

      <RouterLink to="/login">Já tenho conta</RouterLink>
    </section>
  </main>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import api from '../services/api'

const router = useRouter()
const nome = ref('')
const email = ref('')
const senha = ref('')
const mensagem = ref('')
const carregando = ref(false)

async function cadastrar() {
  carregando.value = true
  mensagem.value = ''

  try {
    await api.post('/usuario/salvar', {
      nome: nome.value,
      email: email.value,
      senha: senha.value
    })

    mensagem.value = 'Cadastro realizado! Faça seu login.'
    setTimeout(() => router.push('/login'), 1200)
  } catch {
    mensagem.value = 'Não foi possível cadastrar. Verifique os dados.'
  } finally {
    carregando.value = false
  }
}
</script>
