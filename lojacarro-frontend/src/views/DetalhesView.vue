
<template>
    <main class="pagina">
      <section class="painel">
        <RouterLink to="/">← Voltar para a vitrine</RouterLink>
  
        <p v-if="carregando">Carregando veículo...</p>
        <p v-else-if="erro">{{ erro }}</p>
  
        <div v-else-if="carro">
          <h1>{{ carro.marca }} {{ carro.modelo }}</h1>
  
          <img
            v-if="carro.imagem"
            :src="imagemUrl(carro.imagem)"
            :alt="`${carro.marca} ${carro.modelo}`"
            style="max-width: 100%; border-radius: 8px;"
          >
  
          <p><strong>Ano:</strong> {{ carro.anoModelo || carro.anoFabricacao }}</p>
          <p><strong>Quilometragem:</strong> {{ carro.quilometragem }} km</p>
          <p><strong>Preço:</strong> {{ formatarPreco(carro.preco) }}</p>
        </div>
      </section>
    </main>
  </template>
  
  <script setup>
  import { ref, onMounted } from 'vue'
  import { useRoute } from 'vue-router'
  import api from '../services/api'
  
  const route = useRoute()
  const carro = ref(null)
  const carregando = ref(true)
  const erro = ref('')
  
  function imagemUrl(imagem) {
    if (imagem.startsWith('http')) return imagem
    return `http://18.231.139.24:8080/img/${imagem}`
  }
  
  function formatarPreco(valor) {
    return Number(valor).toLocaleString('pt-BR', {
      style: 'currency',
      currency: 'BRL'
    })
  }
  
  onMounted(async () => {
    try {
      const resposta = await api.get(`/carros/${route.params.id}`)
      carro.value = resposta.data
    } catch {
      erro.value = 'Não foi possível carregar os detalhes do veículo.'
    } finally {
      carregando.value = false
    }
  })
  </script>
  