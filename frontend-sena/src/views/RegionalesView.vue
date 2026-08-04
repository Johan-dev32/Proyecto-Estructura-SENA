<template>
  <div class="container">

    <!-- HEADER -->
    <div class="header">

      <div>
        <h1>🌎 Regionales</h1>
        <p class="subtitle">
          Gestión de regionales del sistema SENA
        </p>
      </div>

      <button class="btn-primary" @click="abrirModal()">
        + Nueva Regional
      </button>

    </div>

    <!-- TABLA -->
    <div class="table-container">

      <table>

        <thead>
          <tr>
            <th>ID</th>
            <th>Nombre</th>
            <th>Código</th>
            <th>Acciones</th>
          </tr>
        </thead>

        <tbody>

          <tr v-for="r in regionales" :key="r.id">

            <td>{{ r.id }}</td>

            <td class="nombre">
              {{ r.nombre }}
            </td>

            <td>
              <span class="codigo">
                {{ r.codigo }}
              </span>
            </td>

            <td>

              <button
                class="btn-edit"
                @click="editar(r)"
              >
                ✏️
              </button>

              <button
                class="btn-delete"
                @click="eliminar(r.id)"
              >
                🗑️
              </button>

            </td>

          </tr>

        </tbody>

      </table>

    </div>

    <!-- MODAL -->
    <div v-if="mostrarModal" class="modal">

      <div class="modal-content">

        <h3>
          {{ editando ? 'Editar' : 'Crear' }} Regional
        </h3>

        <div class="form-group">

          <input
            v-model="form.nombre"
            placeholder="Nombre de la regional"
          />

          <input
            v-model="form.codigo"
            placeholder="Código regional"
          />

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
import { ref, onMounted } from 'vue'
import axios from 'axios'
import Swal from 'sweetalert2'

const API = "http://localhost:8080/api/regionales"

const regionales = ref([])
const mostrarModal = ref(false)
const editando = ref(false)

const form = ref({
  id: null,
  nombre: '',
  codigo: ''
})

const cargar = async () => {
  try {

    const res = await axios.get(API)
    regionales.value = res.data

  } catch {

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
    nombre: '',
    codigo: ''
  }

  editando.value = false
  mostrarModal.value = true
}

const cerrarModal = () => {
  mostrarModal.value = false
}

const editar = (r) => {

  form.value = { ...r }

  editando.value = true
  mostrarModal.value = true
}

const guardar = async () => {

  if (!form.value.nombre || !form.value.codigo) {

    Swal.fire(
      'Campos obligatorios',
      'Completa todos los campos',
      'warning'
    )

    return
  }

  try {

    if (editando.value) {

      await axios.put(
        `${API}/${form.value.id}`,
        form.value
      )

      Swal.fire(
        'Actualizado',
        'Regional actualizada',
        'success'
      )

    } else {

      await axios.post(API, form.value)

      Swal.fire(
        'Guardado',
        'Regional creada',
        'success'
      )
    }

    cerrarModal()
    cargar()

  } catch {

    Swal.fire(
      'Error',
      'No se pudo guardar',
      'error'
    )

  }
}

const eliminar = async (id) => {

  const r = await Swal.fire({
    title: '¿Eliminar regional?',
    text: 'No podrás revertir esto',
    icon: 'warning',
    showCancelButton: true,
    confirmButtonColor: '#39A900',
    cancelButtonColor: '#d33',
    confirmButtonText: 'Sí, eliminar'
  })

  if (r.isConfirmed) {

    await axios.delete(`${API}/${id}`)

    Swal.fire(
      'Eliminado',
      'La regional fue eliminada',
      'success'
    )

    cargar()
  }
}
</script>

<style scoped>

.container{
  padding: 10px;
}

/* HEADER */

.header{
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 25px;
}

.header h1{
  font-size: 32px;
  color: #222;
}

.subtitle{
  color: #777;
  margin-top: 5px;
}

/* BOTONES */

.btn-primary{
  background: #39A900;
  color: white;
  border: none;
  padding: 12px 18px;
  border-radius: 12px;
  cursor: pointer;
  font-weight: bold;
  transition: .3s;
}

.btn-primary:hover{
  background: #2f8f00;
  transform: translateY(-2px);
}

.btn-secondary{
  background: #ddd;
  border: none;
  padding: 12px 18px;
  border-radius: 12px;
  cursor: pointer;
  transition: .3s;
}

.btn-secondary:hover{
  background: #cfcfcf;
}

.btn-edit{
  background: orange;
  border: none;
  padding: 8px 10px;
  border-radius: 8px;
  cursor: pointer;
  margin-right: 8px;
  transition: .3s;
}

.btn-delete{
  background: #e74c3c;
  color: white;
  border: none;
  padding: 8px 10px;
  border-radius: 8px;
  cursor: pointer;
  transition: .3s;
}

.btn-edit:hover,
.btn-delete:hover{
  transform: scale(1.08);
}

/* TABLA */

.table-container{
  background: white;
  border-radius: 18px;
  overflow: hidden;
  box-shadow: 0 5px 15px rgba(0,0,0,.05);
}

table{
  width: 100%;
  border-collapse: collapse;
}

thead{
  background: #39A900;
  color: white;
}

th{
  padding: 16px;
  font-size: 15px;
}

td{
  padding: 16px;
  text-align: center;
  border-bottom: 1px solid #f0f0f0;
}

tbody tr{
  transition: .2s;
}

tbody tr:hover{
  background: #f8fff4;
}

.nombre{
  font-weight: 600;
  color: #333;
}

.codigo{
  background: #eef8e8;
  color: #39A900;
  padding: 6px 12px;
  border-radius: 20px;
  font-weight: bold;
}

/* MODAL */

.modal{
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: rgba(0,0,0,.5);
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 999;
}

.modal-content{
  background: white;
  padding: 30px;
  border-radius: 20px;
  width: 400px;
  animation: aparecer .3s ease;
}

.modal-content h3{
  margin-bottom: 20px;
  font-size: 25px;
}

.form-group input{
  width: 100%;
  padding: 14px;
  margin-bottom: 15px;
  border-radius: 12px;
  border: 1px solid #ddd;
  transition: .3s;
}

.form-group input:focus{
  outline: none;
  border-color: #39A900;
  box-shadow: 0 0 0 4px rgba(57,169,0,.1);
}

.actions{
  display: flex;
  justify-content: space-between;
  gap: 10px;
}


@keyframes aparecer{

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

  .table-container{
    overflow-x: auto;
  }

}

</style>