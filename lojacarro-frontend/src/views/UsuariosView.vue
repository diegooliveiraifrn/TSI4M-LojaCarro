
<template>
    <main class="pagina">
      <section class="painel">
        <RouterLink to="/">← Voltar para a vitrine</RouterLink>
  
        <h1>Usuários cadastrados</h1>
  
        <p v-if="carregando">Carregando usuários...</p>
        <p v-else-if="erro">{{ erro }}</p>
  
        <div v-else>
          <p v-if="usuarios.length === 0">
            Nenhum usuário encontrado.
          </p>
  
          <article
            v-for="usuario in usuarios"
            :key="usuario.id"
            class="usuario"
          >
            <h2>{{ usuario.nome }}</h2>
            <p><strong>E-mail:</strong> {{ usuario.email }}</p>
            <p><strong>Perfil:</strong> {{ usuario.perfil }}</p>
          </article>
        </div>
  
        <button @click="carregarUsuarios" :disabled="carregando">
          Atualizar lista
        </button>
      </section>
    </main>
  </template>
  
  <script setup>
  import { ref, onMounted } from 'vue'
  import api from '../services/api'
  
  const usuarios = ref([])
  const carregando = ref(true)
  const erro = ref('')
  
  async function carregarUsuarios() {
    carregando.value = true
    erro.value = ''
  
    try {
      const resposta = await api.get('/usuario/listar')
      usuarios.value = Array.isArray(resposta.data)
        ? resposta.data
        : []
    } catch {
      erro.value = 'Não foi possível carregar os usuários. Verifique se você tem permissão de administrador.'
    } finally {
      carregando.value = false
    }
  }
  
  onMounted(carregarUsuarios)
  </script>
  