<template>
  <div class="layout">

    <!-- SIDEBAR -->
    <aside class="sidebar">

      <div>

        <div class="logo-box">
          <h1 class="logo">SENA</h1>
          <p class="logo-text">Estructura organizacional</p>
        </div>

        <ul class="menu">

          <li
            :class="{ active: $route.path.includes('/regionales') }"
            @click="ir('/regionales')"
          >
            🌎 Regionales
          </li>

          <li
            :class="{ active: $route.path.includes('/centros') }"
            @click="ir('/centros')"
          >
            🏢 Centros
          </li>

          <li
            :class="{ active: $route.path.includes('/sedes') }"
            @click="ir('/sedes')"
          >
            📍 Sedes
          </li>

          <li
            :class="{ active: $route.path.includes('/ambientes') }"
            @click="ir('/ambientes')"
          >
            🏫 Ambientes
          </li>

        </ul>

      </div>


    </aside>

    <!-- MAIN -->
    <main class="main">

      <!-- TOPBAR -->
      <div class="topbar">

        <div>
          <h2>Bienvenido</h2>
          <p>Sistema de gestión de estructura SENA</p>
        </div>

        <div class="perfil-simple">
          🎓 SENA
        </div>

      </div>

      <!-- CARDS -->
      <div class="cards">

        <div class="card">
          <h3>{{ totalRegionales }}</h3>
          <p>Regionales</p>
        </div>

        <div class="card">
          <h3>{{ totalCentros }}</h3>
          <p>Centros</p>
        </div>

        <div class="card">
          <h3>{{ totalSedes }}</h3>
          <p>Sedes</p>
        </div>

        <div class="card">
          <h3>{{ totalAmbientes }}</h3>
          <p>Ambientes</p>
        </div>

      </div>

      <!-- VISTAS -->
      <router-view />

    </main>

  </div>
</template>

<script setup>
import { useRouter } from 'vue-router'
import { ref, onMounted } from 'vue'
import axios from 'axios'

const router = useRouter()

const totalRegionales = ref(0)
const totalCentros = ref(0)
const totalSedes = ref(0)
const totalAmbientes = ref(0)

const ir = (ruta) => {
  router.push(ruta)
}

onMounted(async () => {

  try {

    const reg = await axios.get('http://localhost:8080/api/regionales')
    const cen = await axios.get('http://localhost:8080/api/centros')
    const sed = await axios.get('http://localhost:8080/api/sedes')
    const amb = await axios.get('http://localhost:8080/api/ambientes')

    totalRegionales.value = reg.data.length
    totalCentros.value = cen.data.length
    totalSedes.value = sed.data.length
    totalAmbientes.value = amb.data.length

  } catch (error) {
    console.error(error)
  }

})
</script>

<style scoped>

*{
  margin: 0;
  padding: 0;
  box-sizing: border-box;
  font-family: 'Segoe UI', sans-serif;
}

.layout{
  display: flex;
  height: 100vh;
  overflow: hidden;
}

/* SIDEBAR */

.sidebar{
  width: 250px;
  background: #39A900;
  color: white;
  display: flex;
  flex-direction: column;
  justify-content: space-between;
  padding: 25px 20px;
}

.logo-box{
  margin-bottom: 40px;
  text-align: center;
}

.logo{
  font-size: 35px;
  font-weight: bold;
}

.logo-text{
  opacity: .8;
  margin-top: 5px;
}

.menu{
  list-style: none;
}

.menu li{
  padding: 14px;
  margin-bottom: 12px;
  border-radius: 12px;
  cursor: pointer;
  transition: .3s;
  font-size: 15px;
}

.menu li:hover{
  background: rgba(255,255,255,.15);
}

.menu .active{
  background: white;
  color: #39A900;
  font-weight: bold;
}

.footer-sidebar{
  text-align: center;
  opacity: .8;
  font-size: 14px;
}

/* MAIN */

.main{
  flex: 1;
  background: #f4f6f9;
  padding: 25px;
  overflow-y: auto;
}

/* TOPBAR */

.topbar{
  background: white;
  border-radius: 18px;
  padding: 20px;
  margin-bottom: 25px;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.topbar h2{
  font-size: 28px;
  color: #222;
}

.topbar p{
  color: #666;
  margin-top: 4px;
}

.perfil-simple{
  background: #39A900;
  color: white;
  padding: 10px 18px;
  border-radius: 12px;
  font-weight: bold;
}

/* CARDS */

.cards{
  display: grid;
  grid-template-columns: repeat(auto-fit,minmax(200px,1fr));
  gap: 20px;
  margin-bottom: 25px;
}

.card{
  background: white;
  padding: 25px;
  border-radius: 18px;
  box-shadow: 0 4px 12px rgba(0,0,0,.05);
  transition: .3s;
}

.card:hover{
  transform: translateY(-3px);
}

.card h3{
  font-size: 30px;
  color: #39A900;
  margin-bottom: 8px;
}

.card p{
  color: #666;
}

/* RESPONSIVE */

@media(max-width:900px){

  .layout{
    flex-direction: column;
  }

  .sidebar{
    width: 100%;
  }

}

</style>