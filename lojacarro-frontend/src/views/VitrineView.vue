
<template>
  <main class="container">
    <header class="topo">
      <h1>LojaCarro</h1>
      <nav>
        <RouterLink to="/login">Entrar</RouterLink>
        <RouterLink to="/cadastro">Cadastrar</RouterLink>
      </nav>
    </header>

    <section class="banner">
      <h2>Encontre seu próximo carro</h2>
      <p>Confira nossos veículos disponíveis.</p>
    </section>

    <p v-if="carregando">Carregando veículos...</p>
    <p v-else-if="erro">{{ erro }}</p>

    <section v-else class="veiculos">
      <RouterLink
        v-for="carro in carros"
        :key="carro.id"
        :to="{ name: 'detalhes', params: { id: carro.id } }"
        class="card"
      >
        <img
          v-if="carro.imagem"
          :src="imagemUrl(carro.imagem)"
          alt="Imagem do veículo"
        >

        <div class="card-conteudo">
          <h3>{{ carro.marca }} {{ carro.modelo }}</h3>
          <p>{{ carro.anoModelo || carro.anoFabricacao }}</p>
          <p>{{ carro.quilometragem }} km</p>
          <strong>{{ formatarPreco(carro.preco) }}</strong>
          <p>Ver detalhes →</p>
        </div>
      </RouterLink>

      <p v-if="carros.length === 0">
        Nenhum veículo disponível no momento.
      </p>
    </section>
  </main>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import api from '../services/api'

const carros = ref([])
const carregando = ref(true)
const erro = ref('')

function formatarPreco(valor) {
  if (valor == null) return 'Consulte o preço'

  return Number(valor).toLocaleString('pt-BR', {
    style: 'currency',
    currency: 'BRL'
  })
}

function imagemUrl(imagem) {
  if (typeof imagem === 'string' && imagem.startsWith('http')) {
    return imagem
  }

  return `http://18.231.139.24:8080/img/${imagem}`
}

onMounted(async () => {
  try {
    const resposta = await api.get('/carros')
    carros.value = resposta.data
  } catch {
    erro.value = 'Não foi possível carregar os veículos.'
  } finally {
    carregando.value = false
  }
})
</script>
