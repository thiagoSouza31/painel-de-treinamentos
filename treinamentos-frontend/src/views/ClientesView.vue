<template>
  <div class="page">

    <!-- Cabeçalho -->
    <div class="page-header">
      <div class="header-left">
        <h1 class="page-title">Clientes</h1>
        <p class="page-subtitle">Gerencie os clientes cadastrados</p>
      </div>
      <button class="btn btn-primary" @click="abrirCadastro">
        <svg xmlns="http://www.w3.org/2000/svg" width="15" height="15" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5" stroke-linecap="round" stroke-linejoin="round">
          <line x1="12" y1="5" x2="12" y2="19"/><line x1="5" y1="12" x2="19" y2="12"/>
        </svg>
        Novo Cliente
      </button>
    </div>

    <!-- Barra de Ferramentas -->
    <div class="toolbar">
      <div class="search-box">
        <input
          v-model="inputBusca"
          @keyup.enter="executarBusca"
          class="search-input"
          placeholder="Buscar clientes..."
          type="text"
        />
        <button v-if="inputBusca" class="clear-btn" @click="limparBusca" title="Limpar busca">
          <svg xmlns="http://www.w3.org/2000/svg" width="13" height="13" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5" stroke-linecap="round" stroke-linejoin="round">
            <line x1="18" y1="6" x2="6" y2="18"/><line x1="6" y1="6" x2="18" y2="18"/>
          </svg>
        </button>
        <button class="search-btn" @click="executarBusca" title="Buscar">
          <svg xmlns="http://www.w3.org/2000/svg" width="15" height="15" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
            <circle cx="11" cy="11" r="8"/><line x1="21" y1="21" x2="16.65" y2="16.65"/>
          </svg>
        </button>
      </div>
      <select class="filter-select" v-model="filtroTipo">
        <option value="TODOS">Todos os campos</option>
        <option value="RAZAO_SOCIAL">Razão Social</option>
        <option value="CPF_CNPJ">CPF / CNPJ</option>
        <option value="PROPRIETARIO">Proprietário</option>
        <option value="DOMINIO">Domínio</option>
      </select>
    </div>

    <!-- Tabela -->
    <div class="table-wrapper">
      <table class="data-table">
        <thead>
          <tr>
            <th>Razão Social</th>
            <th>CPF / CNPJ</th>
            <th>Proprietário</th>
            <th>Telefone</th>
            <th>Plano</th>
            <th>Domínio</th>
            <th class="th-right">Ações</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="carregando">
            <td colspan="7" class="empty-row">Carregando clientes...</td>
          </tr>
          <tr v-else-if="clientesFiltrados.length === 0">
            <td colspan="7" class="empty-row">Nenhum cliente encontrado.</td>
          </tr>
          <template v-else>
            <tr v-for="c in clientesFiltrados" :key="c.id" class="data-row">
              <td class="td-bold">{{ c.razaoSocial }}</td>
              <td class="td-muted">{{ c.cpfCnpj }}</td>
              <td>{{ c.nomeProprietario }}</td>
              <td>{{ c.telefone }}</td>
              <td>{{ formatarPlano(c.plano) }}</td>
              <td class="td-domain">{{ c.dominios ? c.dominios.toUpperCase() : '—' }}</td>
              <td class="td-actions">
                <button class="btn-ghost" @click="abrirEditar(c)" title="Editar cliente">
                  <svg xmlns="http://www.w3.org/2000/svg" width="15" height="15" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                    <path d="M11 4H4a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2v-7"/>
                    <path d="M18.5 2.5a2.121 2.121 0 0 1 3 3L12 15l-4 1 1-4 9.5-9.5z"/>
                  </svg>
                </button>
              </td>
            </tr>
          </template>
        </tbody>
      </table>
    </div>

    <!-- Modal: Cadastrar Cliente -->
    <Teleport to="body">
      <div class="modal-overlay" v-if="modalCadastro" @click.self="fecharCadastro">
        <div class="modal">
          <div class="modal-header">
            <div>
              <h2 class="modal-title">Cadastrar Novo Cliente</h2>
              <p class="modal-desc">Preencha os dados do cliente para adicionar ao sistema</p>
            </div>
            <button class="modal-close" @click="fecharCadastro" aria-label="Fechar">
              <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <line x1="18" y1="6" x2="6" y2="18"/><line x1="6" y1="6" x2="18" y2="18"/>
              </svg>
            </button>
          </div>
          <div class="modal-body">
            <div class="form-group">
              <label class="form-label">Razão Social <span class="required">*</span></label>
              <input class="form-input" v-model="novoCliente.razaoSocial" placeholder="Razão Social da empresa" />
            </div>
            <div class="form-group">
              <label class="form-label">CPF / CNPJ <span class="required">*</span></label>
              <input
                class="form-input"
                :class="{ 'input-error': erroCpfCnpj }"
                :value="novoCliente.cpfCnpj"
                @input="novoCliente.cpfCnpj = mascararCpfCnpj($event.target.value); erroCpfCnpj = ''"
                @blur="validarCampoCpfCnpj(novoCliente.cpfCnpj)"
                placeholder="000.000.000-00 ou 00.000.000/0000-00"
              />
              <span v-if="erroCpfCnpj" class="field-error">{{ erroCpfCnpj }}</span>
            </div>
            <div class="form-group">
              <label class="form-label">Proprietário <span class="required">*</span></label>
              <input class="form-input" v-model="novoCliente.nomeProprietario" placeholder="Nome do proprietário" />
            </div>
            <div class="form-group">
              <label class="form-label">Telefone <span class="required">*</span></label>
              <input
                class="form-input"
                :value="novoCliente.telefone"
                @input="novoCliente.telefone = mascararTelefone($event.target.value)"
                placeholder="(DDD) 00000-0000"
              />
            </div>
            <div class="form-group">
              <label class="form-label">Plano <span class="required">*</span></label>
              <select class="form-select" v-model="novoCliente.plano">
                <option value="" disabled>Selecione o plano</option>
                <option value="PRONTO_NOTA">Pronto Nota</option>
                <option value="PRONTO_EVO">Pronto Evo</option>
                <option value="PRONTO_PLUS">Pronto Plus</option>
                <option value="PRONTO_ULTRA">Pronto Ultra</option>
              </select>
            </div>
            <div class="form-group">
              <label class="form-label">Domínio Prontosoft <span class="required">*</span></label>
              <div class="input-addon">
                <input
                  class="form-input addon-input"
                  :value="novoCliente.dominios"
                  @input="novoCliente.dominios = $event.target.value.toUpperCase()"
                  placeholder="MEUDOMINIO"
                />
                <span class="input-suffix">.prontosoft.com.br</span>
              </div>
            </div>
          </div>
          <div class="modal-footer">
            <button class="btn btn-outline" @click="fecharCadastro">Cancelar</button>
            <button class="btn btn-primary" @click="cadastrar" :disabled="salvando">
              {{ salvando ? 'Cadastrando...' : 'Cadastrar Cliente' }}
            </button>
          </div>
        </div>
      </div>
    </Teleport>

    <!-- Modal: Editar Cliente -->
    <Teleport to="body">
      <div class="modal-overlay" v-if="modalEditar" @click.self="fecharEditar">
        <div class="modal">
          <div class="modal-header">
            <div>
              <h2 class="modal-title">Editar Cliente</h2>
              <p class="modal-desc">Atualize os dados do cliente cadastrado</p>
            </div>
            <button class="modal-close" @click="fecharEditar" aria-label="Fechar">
              <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <line x1="18" y1="6" x2="6" y2="18"/><line x1="6" y1="6" x2="18" y2="18"/>
              </svg>
            </button>
          </div>
          <div class="modal-body">
            <div class="form-group">
              <label class="form-label">Razão Social <span class="required">*</span></label>
              <input class="form-input" v-model="editCliente.razaoSocial" />
            </div>
            <div class="form-group">
              <label class="form-label">CPF / CNPJ <span class="required">*</span></label>
              <input
                class="form-input"
                :class="{ 'input-error': erroCpfCnpj }"
                :value="editCliente.cpfCnpj"
                @input="editCliente.cpfCnpj = mascararCpfCnpj($event.target.value); erroCpfCnpj = ''"
                @blur="validarCampoCpfCnpj(editCliente.cpfCnpj)"
              />
              <span v-if="erroCpfCnpj" class="field-error">{{ erroCpfCnpj }}</span>
            </div>
            <div class="form-group">
              <label class="form-label">Proprietário <span class="required">*</span></label>
              <input class="form-input" v-model="editCliente.nomeProprietario" />
            </div>
            <div class="form-group">
              <label class="form-label">Telefone <span class="required">*</span></label>
              <input
                class="form-input"
                :value="editCliente.telefone"
                @input="editCliente.telefone = mascararTelefone($event.target.value)"
              />
            </div>
            <div class="form-group">
              <label class="form-label">Plano <span class="required">*</span></label>
              <select class="form-select" v-model="editCliente.plano">
                <option value="PRONTO_NOTA">Pronto Nota</option>
                <option value="PRONTO_EVO">Pronto Evo</option>
                <option value="PRONTO_PLUS">Pronto Plus</option>
                <option value="PRONTO_ULTRA">Pronto Ultra</option>
              </select>
            </div>
            <div class="form-group">
              <label class="form-label">Domínio Prontosoft <span class="required">*</span></label>
              <div class="input-addon">
                <input
                  class="form-input addon-input"
                  :value="editCliente.dominios"
                  @input="editCliente.dominios = $event.target.value.toUpperCase()"
                />
                <span class="input-suffix">.prontosoft.com.br</span>
              </div>
            </div>
            <div class="danger-zone">
              <button class="btn btn-danger-outline" @click="confirmarExclusao">
                Excluir cadastro
              </button>
            </div>
          </div>
          <div class="modal-footer">
            <button class="btn btn-outline" @click="fecharEditar">Cancelar</button>
            <button class="btn btn-primary" @click="atualizar" :disabled="salvando">
              {{ salvando ? 'Salvando...' : 'Salvar' }}
            </button>
          </div>
        </div>
      </div>
    </Teleport>

    <!-- Modal: Confirmar Exclusão -->
    <Teleport to="body">
      <div class="modal-overlay" v-if="modalExclusao" @click.self="fecharExclusao">
        <div class="modal modal-sm">
          <div class="modal-header">
            <div>
              <h2 class="modal-title">Confirmar Exclusão</h2>
              <p class="modal-desc">Esta ação não pode ser desfeita</p>
            </div>
            <button class="modal-close" @click="fecharExclusao" aria-label="Fechar">
              <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <line x1="18" y1="6" x2="6" y2="18"/><line x1="6" y1="6" x2="18" y2="18"/>
              </svg>
            </button>
          </div>
          <div class="modal-body">
            <p class="confirm-text">
              Tem certeza que deseja excluir o cliente
              <strong>{{ editCliente.razaoSocial }}</strong>?
            </p>
          </div>
          <div class="modal-footer">
            <button class="btn btn-outline" @click="fecharExclusao">Cancelar</button>
            <button class="btn btn-danger" @click="deletar" :disabled="salvando">
              {{ salvando ? 'Excluindo...' : 'Excluir' }}
            </button>
          </div>
        </div>
      </div>
    </Teleport>

    <!-- Toast de Notificação -->
    <div class="toast" :class="{ 'toast-show': toast.visivel, 'toast-error': toast.erro }">
      <svg v-if="!toast.erro" xmlns="http://www.w3.org/2000/svg" width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5" stroke-linecap="round" stroke-linejoin="round">
        <polyline points="20 6 9 17 4 12"/>
      </svg>
      <svg v-else xmlns="http://www.w3.org/2000/svg" width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5" stroke-linecap="round" stroke-linejoin="round">
        <circle cx="12" cy="12" r="10"/><line x1="12" y1="8" x2="12" y2="12"/><line x1="12" y1="16" x2="12.01" y2="16"/>
      </svg>
      {{ toast.mensagem }}
    </div>

  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { clienteService } from '../services/clienteService'

const clientes = ref([])
const termoBusca = ref('')
const inputBusca = ref('')
const filtroTipo = ref('TODOS')
const filtroTipoAtivo = ref('TODOS')
const carregando = ref(false)
const salvando = ref(false)

const modalCadastro = ref(false)
const modalEditar = ref(false)
const modalExclusao = ref(false)

const novoCliente = ref({ razaoSocial: '', cpfCnpj: '', nomeProprietario: '', telefone: '', plano: '', dominios: '' })
const editCliente = ref({ id: null, razaoSocial: '', cpfCnpj: '', nomeProprietario: '', telefone: '', plano: '', dominios: '' })

const toast = ref({ visivel: false, mensagem: '', erro: false })
let toastTimer = null

const erroCpfCnpj = ref('')

function mascararTelefone(valor) {
  const d = valor.replace(/\D/g, '').slice(0, 11)
  if (d.length === 0) return ''
  if (d.length <= 2) return '(' + d
  if (d.length <= 6) return '(' + d.slice(0, 2) + ') ' + d.slice(2)
  if (d.length <= 10) return '(' + d.slice(0, 2) + ') ' + d.slice(2, 6) + '-' + d.slice(6)
  return '(' + d.slice(0, 2) + ') ' + d.slice(2, 7) + '-' + d.slice(7)
}

function mascararCpfCnpj(valor) {
  const d = valor.replace(/\D/g, '').slice(0, 14)
  if (d.length <= 11) {
    const p = [d.slice(0, 3), d.slice(3, 6), d.slice(6, 9), d.slice(9, 11)]
    let r = p[0]
    if (d.length > 3) r += '.' + p[1]
    if (d.length > 6) r += '.' + p[2]
    if (d.length > 9) r += '-' + p[3]
    return r
  }
  const p = [d.slice(0, 2), d.slice(2, 5), d.slice(5, 8), d.slice(8, 12), d.slice(12, 14)]
  let r = p[0]
  if (d.length > 2)  r += '.' + p[1]
  if (d.length > 5)  r += '.' + p[2]
  if (d.length > 8)  r += '/' + p[3]
  if (d.length > 12) r += '-' + p[4]
  return r
}

function validarCpfCnpj(valor) {
  const d = valor.replace(/\D/g, '')
  if (d.length === 11) return validarCpf(d)
  if (d.length === 14) return validarCnpj(d)
  return false
}

function validarCpf(d) {
  if ([...d].every(c => c === d[0])) return false
  let sum = 0
  for (let i = 0; i < 9; i++) sum += parseInt(d[i]) * (10 - i)
  let first = 11 - (sum % 11)
  if (first >= 10) first = 0
  if (first !== parseInt(d[9])) return false
  sum = 0
  for (let i = 0; i < 10; i++) sum += parseInt(d[i]) * (11 - i)
  let second = 11 - (sum % 11)
  if (second >= 10) second = 0
  return second === parseInt(d[10])
}

function validarCnpj(d) {
  if ([...d].every(c => c === d[0])) return false
  const w1 = [5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2]
  let sum = w1.reduce((acc, w, i) => acc + parseInt(d[i]) * w, 0)
  let first = 11 - (sum % 11)
  if (first >= 10) first = 0
  if (first !== parseInt(d[12])) return false
  const w2 = [6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2]
  sum = w2.reduce((acc, w, i) => acc + parseInt(d[i]) * w, 0)
  let second = 11 - (sum % 11)
  if (second >= 10) second = 0
  return second === parseInt(d[13])
}

function validarCampoCpfCnpj(valor) {
  const digits = valor.replace(/\D/g, '')
  if (!digits) { erroCpfCnpj.value = ''; return }
  if (digits.length < 11) { erroCpfCnpj.value = 'Documento incompleto.'; return }
  erroCpfCnpj.value = validarCpfCnpj(valor) ? '' : 'CPF ou CNPJ inválido.'
}

const clientesFiltrados = computed(() => {
  if (!termoBusca.value.trim()) return clientes.value
  const t = termoBusca.value.toLowerCase()
  return clientes.value.filter(c => {
    switch (filtroTipoAtivo.value) {
      case 'RAZAO_SOCIAL':  return c.razaoSocial?.toLowerCase().includes(t)
      case 'CPF_CNPJ':      return c.cpfCnpj?.toLowerCase().includes(t)
      case 'PROPRIETARIO':  return c.nomeProprietario?.toLowerCase().includes(t)
      case 'DOMINIO':       return c.dominios?.toLowerCase().includes(t)
      default:
        return c.razaoSocial?.toLowerCase().includes(t) ||
               c.nomeProprietario?.toLowerCase().includes(t) ||
               c.cpfCnpj?.toLowerCase().includes(t) ||
               c.dominios?.toLowerCase().includes(t)
    }
  })
})

const formatarPlano = (plano) => {
  const map = {
    PRONTO_NOTA: 'Pronto Nota',
    PRONTO_EVO: 'Pronto Evo',
    PRONTO_PLUS: 'Pronto Plus',
    PRONTO_ULTRA: 'Pronto Ultra',
  }
  return map[plano] || plano || '—'
}

function executarBusca() {
  termoBusca.value = inputBusca.value
  filtroTipoAtivo.value = filtroTipo.value
}

function limparBusca() {
  inputBusca.value = ''
  termoBusca.value = ''
  filtroTipo.value = 'TODOS'
  filtroTipoAtivo.value = 'TODOS'
}

const mostrarToast = (mensagem, erro = false) => {
  clearTimeout(toastTimer)
  toast.value = { visivel: true, mensagem, erro }
  toastTimer = setTimeout(() => { toast.value.visivel = false }, 3500)
}

onMounted(carregarClientes)

async function carregarClientes() {
  carregando.value = true
  try {
    const { data } = await clienteService.listar()
    clientes.value = data
  } catch {
    mostrarToast('Erro ao carregar clientes. Verifique se o servidor está ativo.', true)
  } finally {
    carregando.value = false
  }
}

function abrirCadastro() {
  novoCliente.value = { razaoSocial: '', cpfCnpj: '', nomeProprietario: '', telefone: '', plano: '', dominios: '' }
  erroCpfCnpj.value = ''
  modalCadastro.value = true
}

function fecharCadastro() {
  modalCadastro.value = false
  erroCpfCnpj.value = ''
}

async function cadastrar() {
  const nc = novoCliente.value
  if (!nc.razaoSocial?.trim() || !nc.cpfCnpj?.trim() || !nc.nomeProprietario?.trim() ||
      !nc.telefone?.trim() || !nc.plano || !nc.dominios?.trim()) {
    mostrarToast('Preencha todos os campos obrigatórios.', true)
    return
  }
  if (!validarCpfCnpj(nc.cpfCnpj)) {
    erroCpfCnpj.value = 'CPF ou CNPJ inválido.'
    return
  }
  salvando.value = true
  try {
    const { data } = await clienteService.cadastrar(nc)
    clientes.value.push(data)
    fecharCadastro()
    mostrarToast('Cliente cadastrado com sucesso!')
  } catch (err) {
    const msg = err.response?.data?.message || 'Erro ao cadastrar cliente.'
    mostrarToast(msg, true)
  } finally {
    salvando.value = false
  }
}

function abrirEditar(c) {
  editCliente.value = { ...c }
  erroCpfCnpj.value = ''
  modalEditar.value = true
}

function fecharEditar() {
  modalEditar.value = false
  erroCpfCnpj.value = ''
}

async function atualizar() {
  const ec = editCliente.value
  if (!ec.razaoSocial?.trim() || !ec.cpfCnpj?.trim() || !ec.nomeProprietario?.trim() ||
      !ec.telefone?.trim() || !ec.plano || !ec.dominios?.trim()) {
    mostrarToast('Preencha todos os campos obrigatórios.', true)
    return
  }
  if (!validarCpfCnpj(ec.cpfCnpj)) {
    erroCpfCnpj.value = 'CPF ou CNPJ inválido.'
    return
  }
  salvando.value = true
  try {
    const { data } = await clienteService.atualizar(editCliente.value.id, editCliente.value)
    const idx = clientes.value.findIndex(c => c.id === editCliente.value.id)
    if (idx !== -1) clientes.value[idx] = data
    fecharEditar()
    mostrarToast('Cliente atualizado com sucesso!')
  } catch (err) {
    const msg = err.response?.data?.message || 'Erro ao atualizar cliente.'
    mostrarToast(msg, true)
  } finally {
    salvando.value = false
  }
}

function confirmarExclusao() {
  modalExclusao.value = true
}

function fecharExclusao() {
  modalExclusao.value = false
}

async function deletar() {
  salvando.value = true
  try {
    await clienteService.deletar(editCliente.value.id)
    clientes.value = clientes.value.filter(c => c.id !== editCliente.value.id)
    fecharExclusao()
    fecharEditar()
    mostrarToast('Cliente excluído com sucesso!')
  } catch {
    mostrarToast('Erro ao excluir cliente.', true)
  } finally {
    salvando.value = false
  }
}
</script>

<style scoped>
/* ── Layout da página ── */
.page {
  display: flex;
  flex-direction: column;
  height: 100vh;
  overflow: hidden;
  background: var(--bg-main);
}

/* ── Cabeçalho ── */
.page-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 2rem 2rem 1rem;
  border-bottom: 1px solid var(--border);
  flex-shrink: 0;
  background: var(--bg-main);
}

.page-title {
  font-size: 1.75rem;
  font-weight: 700;
  color: var(--text-primary);
  line-height: 1.2;
}

.page-subtitle {
  color: var(--text-secondary);
  margin-top: 0.2rem;
  font-size: 13.5px;
}

/* ── Barra de ferramentas ── */
.toolbar {
  display: flex;
  align-items: center;
  gap: 0.75rem;
  padding: 1rem 2rem;
  border-bottom: 1px solid var(--border);
  flex-shrink: 0;
  background: var(--bg-main);
}

.search-box {
  position: relative;
  flex: 1;
}

.filter-select {
  height: 36px;
  padding: 0 2rem 0 0.75rem;
  border: 1px solid var(--border);
  border-radius: 8px;
  font-size: 13.5px;
  color: var(--text-primary);
  background: var(--bg-card);
  outline: none;
  cursor: pointer;
  font-family: inherit;
  transition: border-color 0.15s;
  appearance: none;
  background-image: url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' width='12' height='12' viewBox='0 0 24 24' fill='none' stroke='%2364748b' stroke-width='2.5'%3E%3Cpolyline points='6 9 12 15 18 9'/%3E%3C/svg%3E");
  background-repeat: no-repeat;
  background-position: right 0.6rem center;
  flex-shrink: 0;
  width: 180px;
}

.filter-select:focus {
  border-color: var(--primary);
}

.search-input {
  width: 100%;
  height: 36px;
  padding: 0 4.5rem 0 0.75rem;
  border: 1px solid var(--border);
  border-radius: 8px;
  font-size: 13.5px;
  color: var(--text-primary);
  background: var(--bg-card);
  outline: none;
  transition: border-color 0.15s;
  font-family: inherit;
}

.search-input:focus {
  border-color: var(--primary);
}

.search-input::placeholder {
  color: var(--text-muted);
}

.clear-btn {
  position: absolute;
  right: 36px;
  top: 0;
  height: 36px;
  width: 30px;
  display: flex;
  align-items: center;
  justify-content: center;
  border: none;
  background: transparent;
  color: var(--danger);
  cursor: pointer;
  transition: color 0.15s;
}

.clear-btn:hover {
  color: var(--danger-hover);
}

.search-btn {
  position: absolute;
  right: 0;
  top: 0;
  height: 36px;
  width: 36px;
  display: flex;
  align-items: center;
  justify-content: center;
  border: none;
  background: transparent;
  color: var(--text-muted);
  cursor: pointer;
  border-radius: 0 8px 8px 0;
  transition: color 0.15s, background 0.15s;
}

.search-btn:hover {
  color: var(--primary);
  background: #f1f5f9;
}

/* ── Tabela ── */
.table-wrapper {
  flex: 1;
  overflow-y: auto;
  overflow-x: auto;
  padding: 0 2rem 1.5rem;
}

.data-table {
  width: 100%;
  border-collapse: collapse;
}

.data-table thead {
  position: sticky;
  top: 0;
  z-index: 10;
  background: var(--bg-main);
}

.data-table th {
  text-align: left;
  padding: 0.75rem 1rem;
  font-size: 13px;
  font-weight: 600;
  color: var(--text-primary);
  border-bottom: 1px solid var(--border);
  white-space: nowrap;
}

.th-right {
  text-align: left;
}

.data-row {
  border-bottom: 1px solid var(--border);
  transition: background 0.12s;
}

.data-row:hover {
  background: #f1f5f9;
}

.data-table td {
  padding: 1rem;
  font-size: 13.5px;
  color: var(--text-primary);
  vertical-align: middle;
}

.td-bold {
  font-weight: 400;
}

.td-muted {
  color: var(--text-secondary);
}

.td-domain {
  font-weight: 500;
  font-size: 13px;
}

.td-actions {
  text-align: left;
}

.empty-row {
  text-align: center;
  padding: 3rem 1rem !important;
  color: var(--text-muted);
  font-size: 13.5px;
}

/* ── Botões ── */
.btn {
  display: inline-flex;
  align-items: center;
  gap: 0.4rem;
  padding: 0 0.9rem;
  height: 36px;
  border-radius: 8px;
  font-size: 13.5px;
  font-weight: 500;
  cursor: pointer;
  border: 1px solid transparent;
  transition: background 0.15s, border-color 0.15s, opacity 0.15s;
  font-family: inherit;
  white-space: nowrap;
}

.btn:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

.btn-primary {
  background: var(--primary);
  color: #fff;
  border-color: var(--primary);
}

.btn-primary:not(:disabled):hover {
  background: var(--primary-hover);
  border-color: var(--primary-hover);
}

.btn-outline {
  background: transparent;
  color: var(--text-primary);
  border-color: var(--border);
}

.btn-outline:hover {
  background: #f1f5f9;
}

.btn-danger {
  background: var(--danger);
  color: #fff;
  border-color: var(--danger);
}

.btn-danger:not(:disabled):hover {
  background: var(--danger-hover);
}

.btn-danger-outline {
  background: transparent;
  color: var(--danger);
  border-color: rgba(239, 68, 68, 0.35);
  height: 30px;
  font-size: 12.5px;
}

.btn-danger-outline:hover {
  background: var(--danger-light);
}

.btn-ghost {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  width: 32px;
  height: 32px;
  border: none;
  border-radius: 6px;
  background: transparent;
  color: var(--text-secondary);
  cursor: pointer;
  transition: background 0.12s, color 0.12s;
}

.btn-ghost:hover {
  background: #e2e8f0;
  color: var(--text-primary);
}

/* ── Modal ── */
.modal-overlay {
  position: fixed;
  inset: 0;
  background: rgba(0, 0, 0, 0.45);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 1000;
  padding: 1rem;
  animation: fadeIn 0.15s ease;
}

@keyframes fadeIn {
  from { opacity: 0; }
  to   { opacity: 1; }
}

.modal {
  background: var(--bg-card);
  border-radius: 12px;
  width: 100%;
  max-width: 500px;
  box-shadow: 0 20px 60px rgba(0, 0, 0, 0.18);
  animation: slideUp 0.18s ease;
  overflow: hidden;
}

.modal-sm {
  max-width: 420px;
}

@keyframes slideUp {
  from { transform: translateY(12px); opacity: 0.5; }
  to   { transform: translateY(0);    opacity: 1; }
}

.modal-header {
  display: flex;
  align-items: flex-start;
  justify-content: space-between;
  padding: 1.25rem 1.5rem 0;
}

.modal-title {
  font-size: 1.05rem;
  font-weight: 600;
  color: var(--text-primary);
}

.modal-desc {
  font-size: 12.5px;
  color: var(--text-secondary);
  margin-top: 0.2rem;
}

.modal-close {
  display: flex;
  align-items: center;
  justify-content: center;
  width: 28px;
  height: 28px;
  border: none;
  background: transparent;
  color: var(--text-muted);
  border-radius: 6px;
  cursor: pointer;
  transition: background 0.12s, color 0.12s;
  flex-shrink: 0;
}

.modal-close:hover {
  background: #f1f5f9;
  color: var(--text-primary);
}

.modal-body {
  padding: 1.25rem 1.5rem;
  display: flex;
  flex-direction: column;
  gap: 1rem;
}

.modal-footer {
  display: flex;
  justify-content: flex-end;
  gap: 0.5rem;
  padding: 0 1.5rem 1.25rem;
}

/* ── Formulário ── */
.form-group {
  display: flex;
  flex-direction: column;
  gap: 0.35rem;
}

.form-label {
  font-size: 13px;
  font-weight: 500;
  color: var(--text-primary);
}

.required {
  color: var(--danger);
  margin-left: 1px;
}

.form-input,
.form-select {
  height: 38px;
  padding: 0 0.75rem;
  border: 1px solid var(--border);
  border-radius: 8px;
  font-size: 13.5px;
  color: var(--text-primary);
  background: var(--bg-card);
  outline: none;
  transition: border-color 0.15s;
  font-family: inherit;
  width: 100%;
}

.form-input:focus,
.form-select:focus {
  border-color: var(--primary);
}

.form-input::placeholder {
  color: var(--text-muted);
}

.form-select {
  cursor: pointer;
  appearance: none;
  background-image: url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' width='12' height='12' viewBox='0 0 24 24' fill='none' stroke='%2364748b' stroke-width='2.5'%3E%3Cpolyline points='6 9 12 15 18 9'/%3E%3C/svg%3E");
  background-repeat: no-repeat;
  background-position: right 0.75rem center;
  padding-right: 2.25rem;
}

.input-addon {
  display: flex;
}

.addon-input {
  border-radius: 8px 0 0 8px;
  border-right: none;
}

.input-suffix {
  display: flex;
  align-items: center;
  padding: 0 0.75rem;
  background: #f1f5f9;
  border: 1px solid var(--border);
  border-left: none;
  border-radius: 0 8px 8px 0;
  font-size: 12.5px;
  color: var(--text-secondary);
  white-space: nowrap;
  user-select: none;
}

.input-error {
  border-color: var(--danger) !important;
}

.field-error {
  font-size: 12px;
  color: var(--danger);
}

.danger-zone {
  padding-top: 0.75rem;
  border-top: 1px solid var(--border);
}

.confirm-text {
  font-size: 13.5px;
  color: var(--text-secondary);
  line-height: 1.6;
}

/* ── Toast ── */
.toast {
  position: fixed;
  bottom: 1.5rem;
  right: 1.5rem;
  display: flex;
  align-items: center;
  gap: 0.5rem;
  padding: 0.65rem 1rem;
  background: #0f172a;
  color: #fff;
  border-radius: 8px;
  font-size: 13px;
  font-weight: 500;
  box-shadow: var(--shadow-md);
  z-index: 9999;
  transform: translateY(8px);
  opacity: 0;
  pointer-events: none;
  transition: opacity 0.25s, transform 0.25s;
}

.toast-show {
  opacity: 1;
  transform: translateY(0);
}

.toast-error {
  background: var(--danger);
}
</style>
