<template>
  <div class="container">

    <!-- HEADER -->
    <div class="header">

      <div>
        <h1>📍 Sedes</h1>
        <p class="subtitulo">
          Gestión de sedes del sistema SENA
        </p>
      </div>

      <button class="btn-primary" @click="abrirModal()">
        + Nueva
      </button>

    </div>

    <!-- BUSCADOR -->
    <input
      v-model="busqueda"
      class="buscador"
      placeholder="Buscar sede..."
    />

    <!-- TABLA -->
    <div class="table-container">

      <table>

        <thead>
          <tr>
            <th>ID</th>
            <th>Dirección</th>
            <th>Teléfono</th>
            <th>Centro</th>
            <th>Acciones</th>
          </tr>
        </thead>

        <tbody>

          <tr
            v-for="s in sedesPaginadas"
            :key="s.id"
          >

            <td>{{ s.id }}</td>

            <td>
              <strong>{{ s.direccion }}</strong>
            </td>

            <td>{{ s.telefonoFijo }}</td>

            <td>

              <span class="badge">
                {{
                  centros.find(c => c.id === s.idCentro)?.nombre
                  || 'Sin centro'
                }}
              </span>

            </td>

            <td class="acciones">

              <button
                class="btn-edit"
                @click="editar(s)"
              >
                ✏️
              </button>

              <button
                class="btn-delete"
                @click="eliminar(s.id)"
              >
                🗑️
              </button>

            </td>

          </tr>

        </tbody>

      </table>

    </div>

    <!-- PAGINACIÓN -->
    <div class="paginacion">

      <button
        @click="pagina--"
        :disabled="pagina === 1"
      >
        ⬅
      </button>

      <span>
        Página {{ pagina }} de {{ totalPaginas }}
      </span>

      <button
        @click="pagina++"
        :disabled="pagina === totalPaginas"
      >
        ➡
      </button>

    </div>

    <!-- MODAL -->
    <div v-if="mostrarModal" class="modal">

      <div class="modal-content">

        <h3>
          {{ editando ? 'Editar' : 'Crear' }} Sede
        </h3>

        <div class="form-group">

          <input
            v-model="form.direccion"
            placeholder="Dirección"
          />

          <input
            v-model="form.telefonoFijo"
            placeholder="Teléfono"
          />

          <select v-model="centroSeleccionado">

            <option disabled value="">
              Seleccione centro
            </option>

            <option
              v-for="c in centros"
              :key="c.id"
              :value="c.id"
            >
              {{ c.nombre }}
            </option>

          </select>

        </div>

        <div class="actions">

          <button
            class="btn-primary"
            @click="guardar"
          >
            Guardar
          </button>

          <button
            class="btn-secondary"
            @click="cerrarModal"
          >
            Cancelar
          </button>

        </div>

      </div>

    </div>

  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import axios from 'axios'
import Swal from 'sweetalert2'

const API = "http://localhost:8080/api/sedes"
const API_CENTROS = "http://localhost:8080/api/centros"

const sedes = ref([])
const centros = ref([])

const mostrarModal = ref(false)
const editando = ref(false)

const pagina = ref(1)
const porPagina = 10

const busqueda = ref('')

const centroSeleccionado = ref('')

const form = ref({
  id: null,
  direccion: '',
  telefonoFijo: ''
})

const sedesFiltradas = computed(() => {

  return sedes.value.filter(s =>

    s.direccion.toLowerCase().includes(
      busqueda.value.toLowerCase()
    )

  )
})

const sedesPaginadas = computed(() => {

  const inicio = (pagina.value - 1) * porPagina

  return sedesFiltradas.value.slice(
    inicio,
    inicio + porPagina
  )
})

const totalPaginas = computed(() => {

  return Math.max(
    1,
    Math.ceil(sedesFiltradas.value.length / porPagina)
  )
})

const cargar = async () => {

  try {

    const res = await axios.get(API)
    sedes.value = res.data

    const resCentros = await axios.get(API_CENTROS)
    centros.value = resCentros.data

  } catch (e) {

    console.error(e)

    Swal.fire(
      'Error',
      'No se pudieron cargar los datos',
      'error'
    )
  }
}

onMounted(cargar)

const abrirModal = () => {

  form.value = {
    id: null,
    direccion: '',
    telefonoFijo: ''
  }

  centroSeleccionado.value = ''

  editando.value = false
  mostrarModal.value = true
}

const cerrarModal = () => {
  mostrarModal.value = false
}

const editar = (s) => {

  form.value = {
    id: s.id,
    direccion: s.direccion,
    telefonoFijo: s.telefonoFijo
  }

  centroSeleccionado.value =
    s.idCentro || ''

  editando.value = true
  mostrarModal.value = true
}

const guardar = async () => {

  if (
    !form.value.direccion ||
    !form.value.telefonoFijo ||
    !centroSeleccionado.value
  ) {

    Swal.fire(
      'Campos obligatorios',
      'Completa todos los campos',
      'warning'
    )

    return
  }

  const payload = {
    direccion: form.value.direccion,
    telefonoFijo: form.value.telefonoFijo,
    idCentro: centroSeleccionado.value
  }

  try {

    if (editando.value) {

      await axios.put(
        `${API}/${form.value.id}`,
        payload
      )

      Swal.fire(
        'Actualizado',
        'Sede actualizada',
        'success'
      )

    } else {

      await axios.post(API, payload)

      Swal.fire(
        'Guardado',
        'Sede creada',
        'success'
      )
    }

    cerrarModal()
    cargar()

  } catch (error) {

    console.error(error)

    Swal.fire(
      'Error',
      'Verifica los datos',
      'error'
    )
  }
}

const eliminar = async (id) => {

  const res = await Swal.fire({
    title: '¿Eliminar sede?',
    text: 'Esta acción no se puede deshacer',
    icon: 'warning',
    showCancelButton: true,
    confirmButtonColor: '#39A900',
    cancelButtonColor: '#d33',
    confirmButtonText: 'Sí, eliminar'
  })

  if (res.isConfirmed) {

    try {

      await axios.delete(`${API}/${id}`)

      Swal.fire(
        'Eliminado',
        'Sede eliminada',
        'success'
      )

      cargar()

    } catch {

      Swal.fire(
        'Error',
        'No se pudo eliminar',
        'error'
      )
    }
  }
}
</script>

<style scoped>

.container{
  padding: 30px;
}

/* HEADER */

.header{
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.header h1{
  font-size: 32px;
  color: #222;
}

.subtitulo{
  color: #777;
  margin-top: 5px;
}

/* BOTONES */

.btn-primary{
  background: #39A900;
  color: white;
  border: none;
  padding: 12px 18px;
  border-radius: 10px;
  cursor: pointer;
  font-weight: 600;
  transition: .3s;
}

.btn-primary:hover{
  background: #2f8b00;
}

.btn-secondary{
  background: #dcdcdc;
  border: none;
  padding: 12px 18px;
  border-radius: 10px;
  cursor: pointer;
}

/* BUSCADOR */

.buscador{
  width: 100%;
  padding: 12px;
  border-radius: 10px;
  border: 1px solid #ccc;
  margin-bottom: 20px;
  outline: none;
}

.buscador:focus{
  border-color: #39A900;
}

/* TABLA */

.table-container{
  background: white;
  border-radius: 16px;
  overflow: hidden;
  overflow-x: auto;
  box-shadow: 0 4px 15px rgba(0,0,0,.05);
}

table{
  width: 100%;
  border-collapse: collapse;
}

thead{
  background: #39A900;
  color: white;
}

th, td{
  padding: 14px;
  text-align: center;
}

tbody tr{
  transition: .2s;
}

tbody tr:hover{
  background: #f7fff2;
}

tr:nth-child(even){
  background: #fafafa;
}

.badge{
  background: #e9f8df;
  color: #2f8b00;
  padding: 6px 10px;
  border-radius: 20px;
  font-size: 13px;
  font-weight: 600;
}

/* ACCIONES */

.acciones{
  display: flex;
  justify-content: center;
  gap: 8px;
}

.btn-edit{
  background: orange;
  border: none;
  padding: 8px 10px;
  border-radius: 8px;
  cursor: pointer;
}

.btn-delete{
  background: #e74c3c;
  color: white;
  border: none;
  padding: 8px 10px;
  border-radius: 8px;
  cursor: pointer;
}

/* PAGINACIÓN */

.paginacion{
  margin-top: 20px;
  display: flex;
  justify-content: center;
  align-items: center;
  gap: 15px;
}

.paginacion button{
  background: #39A900;
  color: white;
  border: none;
  padding: 8px 12px;
  border-radius: 8px;
  cursor: pointer;
}

.paginacion button:disabled{
  background: #ccc;
  cursor: not-allowed;
}

/* MODAL */

.modal{
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: rgba(0,0,0,.4);
  display: flex;
  justify-content: center;
  align-items: center;
}

.modal-content{
  background: white;
  padding: 30px;
  border-radius: 16px;
  width: 380px;
  animation: fadeIn .3s ease;
}

.modal-content h3{
  margin-bottom: 20px;
  color: #222;
}

.form-group input,
.form-group select{
  width: 100%;
  padding: 12px;
  margin-bottom: 12px;
  border-radius: 10px;
  border: 1px solid #ccc;
  outline: none;
}

.form-group input:focus,
.form-group select:focus{
  border-color: #39A900;
}

.actions{
  display: flex;
  justify-content: space-between;
  margin-top: 10px;
}


@keyframes fadeIn{

  from{
    opacity: 0;
    transform: scale(.9);
  }

  to{
    opacity: 1;
    transform: scale(1);
  }
}


@media(max-width:700px){

  .header{
    flex-direction: column;
    gap: 15px;
    align-items: flex-start;
  }

  .modal-content{
    width: 90%;
  }
}

</style>