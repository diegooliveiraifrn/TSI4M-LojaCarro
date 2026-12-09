
<template>
    <main class="pagina">
      <section class="painel">
        <RouterLink to="/">← Voltar para a vitrine</RouterLink>
  
        <h1>Meu Perfil</h1>
  
        <div v-if="usuario">
          <p><strong>Nome:</strong> {{ usuario.nome }}</p>
          <p><strong>E-mail:</strong> {{ usuario.email }}</p>
          <p><strong>Perfil:</strong> {{ usuario.perfil }}</p>
        </div>
  
        <p v-else>
          Você precisa fazer login para visualizar seu perfil.
        </p>
  
        <RouterLink v-if="!usuario" to="/login">
          Entrar
        </RouterLink>
      </section>
    </main>
  </template>
  
  <script setup>
  import { ref, onMounted } from 'vue'
  
  const usuario = ref(null)
  
  onMounted(() => {
    const dados = localStorage.getItem('usuario')
  
    if (dados) {
      try {
        usuario.value = JSON.parse(dados)
      } catch {
        usuario.value = null
      }
    }
  })
  </script>
  