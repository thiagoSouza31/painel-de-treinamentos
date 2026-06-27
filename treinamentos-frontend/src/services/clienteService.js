import axios from 'axios'

const api = axios.create({
  baseURL: 'http://localhost:8080',
  headers: {
    'Content-Type': 'application/json'
  }
})

export const clienteService = {

  listar() {
    return api.get('/cliente')
  },

  buscarPorId(id) {
    return api.get(`/cliente/${id}`)
  },

  buscarPorRazaoSocial(razaoSocial) {
    return api.get(`/cliente/buscar/razao?razaoSocial=${razaoSocial}`)
  },

  buscarPorProprietario(nomeProprietario) {
    return api.get(`/cliente/buscar/proprietario?nomeProprietario=${nomeProprietario}`)
  },

  buscarPorDominio(dominio) {
    return api.get(`/cliente/buscar/dominio?dominio=${dominio}`)
  },

  cadastrar(dados) {
    return api.post('/cliente', dados)
  },

  atualizar(id, dados) {
    return api.put(`/cliente/${id}`, dados)
  },

  deletar(id) {
    return api.delete(`/cliente/${id}`)
  }
}