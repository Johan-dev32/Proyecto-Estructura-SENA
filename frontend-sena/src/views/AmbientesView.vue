<template>
  <div class="container">

    <div class="header">

      <div>
        <h1>🏫 Ambientes</h1>
        <p class="subtitulo">
          Gestión de ambientes del sistema SENA
        </p>
      </div>

      <button class="btn-primary" @click="abrirModal()">
        + Nuevo
      </button>

    </div>

    <input
      v-model="busqueda"
      class="buscador"
      placeholder="Buscar ambiente..."
    />

    <div class="table-container">

      <table>

        <thead>
          <tr>
            <th>ID</th>
            <th>Número</th>
            <th>Nombre</th>
            <th>Sede</th>
            <th>Acciones</th>
          </tr>
        </thead>

        <tbody>

          <tr
            v-for="a in ambientesPaginados"
            :key="a.id"
          >

            <td>{{ a.id }}</td>

            <td>
              <strong>{{ a.numero }}</strong>
            </td>

            <td>{{ a.nombre }}</td>

            <td>

              <span class="badge">
                {{
                  sedes.find(s => s.id === a.idSede)?.direccion
                  || 'Sin sede'
                }}
              </span>

            </td>

            <td class="acciones">

              <button
                class="btn-edit"
                @click="editar(a)"
              >
                ✏️
              </button>

              <button
                class="btn-delete"
                @click="eliminar(a.id)"
              >
                🗑️
              </button>

            </td>

          </tr>

        </tbody>

      </table>

    </div>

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

    <div v-if="mostrarModal" class="modal">

      <div class="modal-content">

        <h3>
          {{ editando ? 'Editar' : 'Crear' }} Ambiente
        </h3>

        <div class="form-group">

          <input
            v-model="form.numero"
            placeholder="Número"
          />

          <input
            v-model="form.nombre"
            placeholder="Nombre"
          />

          <select v-model="sedeSeleccionada">

            <option disabled value="">
              Seleccione sede
            </option>

            <option
              v-for="s in sedes"
              :key="s.id"
              :value="s.id"
            >
              {{ s.direccion }}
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

const API = 'http://localhost:8080/api/ambientes'
const API_SEDES = 'http://localhost:8080/api/sedes'

const ambientes = ref([])
const sedes = ref([])

const mostrarModal = ref(false)
const editando = ref(false)

const pagina = ref(1)
const porPagina = 10

const busqueda = ref('')

const sedeSeleccionada = ref('')

const form = ref({
  id: null,
  numero: '',
  nombre: ''
})

const ambientesFiltrados = computed(() => {
  return ambientes.value.filter(a =>
    a.nombre.toLowerCase().includes(busqueda.value.toLowerCase()) ||
    a.numero.toLowerCase().includes(busqueda.value.toLowerCase())
  )
})

const ambientesPaginados = computed(() => {
  const inicio = (pagina.value - 1) * porPagina
  return ambientesFiltrados.value.slice(inicio, inicio + porPagina)
})

const totalPaginas = computed(() => {
  return Math.max(
    1,
    Math.ceil(ambientesFiltrados.value.length / porPagina)
  )
})

const cargar = async () => {
  try {

    const res = await axios.get(API)
    ambientes.value = res.data

    const sed = await axios.get(API_SEDES)
    sedes.value = sed.data

  } catch (error) {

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
    numero: '',
    nombre: ''
  }

  sedeSeleccionada.value = ''

  editando.value = false
  mostrarModal.value = true
}

const cerrarModal = () => {
  mostrarModal.value = false
}

const editar = (a) => {

  form.value = {
    id: a.id,
    numero: a.numero,
    nombre: a.nombre
  }

  sedeSeleccionada.value = a.idSede

  editando.value = true
  mostrarModal.value = true
}

const guardar = async () => {

  if (
    !form.value.numero ||
    !form.value.nombre ||
    !sedeSeleccionada.value
  ) {

    Swal.fire(
      'Campos obligatorios',
      'Completa todos los campos',
      'warning'
    )

    return
  }

  const payload = {
    numero: form.value.numero,
    nombre: form.value.nombre,
    idSede: sedeSeleccionada.value
  }

  try {

    if (editando.value) {

      await axios.put(
        `${API}/${form.value.id}`,
        payload
      )

      Swal.fire(
        'Actualizado',
        'Ambiente actualizado',
        'success'
      )

    } else {

      await axios.post(API, payload)

      Swal.fire(
        'Guardado',
        'Ambiente creado',
        'success'
      )

    }

    cerrarModal()
    cargar()

  } catch {

    Swal.fire(
      'Error',
      'Verifica los datos',
      'error'
    )
  }
}

const eliminar = async (id) => {

  const res = await Swal.fire({
    title: '¿Eliminar ambiente?',
    text: 'Esta acción no se puede deshacer',
    icon: 'warning',
    showCancelButton: true,
    confirmButtonColor: '#39A900',
    cancelButtonColor: '#d33',
    confirmButtonText: 'Sí, eliminar'
  })

  if (res.isConfirmed) {

    await axios.delete(`${API}/${id}`)

    Swal.fire(
      'Eliminado',
      'Ambiente eliminado',
      'success'
    )

    cargar()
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