
<template>
    <main class="pagina">
      <section class="painel">
        <header>
          <RouterLink to="/">← Voltar para a vitrine</RouterLink>
          <h1>Meus Agendamentos</h1>
          <p>Acompanhe seus agendamentos de visita.</p>
        </header>
  
        <p v-if="carregando">Carregando agendamentos...</p>
  
        <p v-else-if="erro">{{ erro }}</p>
  
        <section v-else-if="agendamentos.length">
          <article
            v-for="(agendamento, index) in agendamentos"
            :key="agendamento.id || index"
            class="agendamento"
          >
            <h2>Agendamento {{ index + 1 }}</h2>
  
            <p
              v-for="[campo, valor] in Object.entries(agendamento)"
              :key="campo"
            >
              <strong>{{ formatarCampo(campo) }}:</strong>
              {{ formatarValor(valor) }}
            </p>
          </article>
        </section>
  
        <p v-else>
          Você ainda não possui agendamentos.
        </p>
  
        <button @click="carregarAgendamentos" :disabled="carregando">
          Atualizar
        </button>
      </section>
    </main>
  </template>
  
  <script setup>
  import { ref, onMounted } from 'vue'
  import api from '../services/api'
  
  const agendamentos = ref([])
  const carregando = ref(true)
  const erro = ref('')
  
  function formatarCampo(campo) {
    return campo
      .replace(/([A-Z])/g, ' $1')
      .replace(/^./, letra => letra.toUpperCase())
  }
  
  function formatarValor(valor) {
    if (valor === null || valor === undefined) return 'Não informado'
  
    if (typeof valor === 'object') {
      return JSON.stringify(valor)
    }
  
    return valor
  }
  
  async function carregarAgendamentos() {
    carregando.value = true
    erro.value = ''
  
    try {
      const resposta = await api.get('/agendamentos')
      agendamentos.value = Array.isArray(resposta.data)
        ? resposta.data
        : []
    } catch {
      erro.value = 'Não foi possível carregar os agendamentos. Faça login e tente novamente.'
    } finally {
      carregando.value = false
    }
  }
  
  onMounted(carregarAgendamentos)
  </script>
  