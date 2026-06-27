<template>
  <div class="layout">

    <!-- Sidebar -->
    <aside class="sidebar">
      <!-- Logo + usuário -->
      <div class="sidebar-header">
        <div class="sidebar-avatar">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <circle cx="12" cy="8" r="4"/>
            <path d="M4 20c0-4 3.6-7 8-7s8 3 8 7"/>
          </svg>
        </div>
        <div class="sidebar-user">
          <span class="sidebar-username">Thiago</span>
          <span class="sidebar-email">thiago@prontosoft.com.br</span>
        </div>
      </div>

      <!-- Navegação -->
      <nav class="sidebar-nav">
        <RouterLink to="/clientes" class="nav-item">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <path d="M17 21v-2a4 4 0 0 0-4-4H5a4 4 0 0 0-4 4v2"/>
            <circle cx="9" cy="7" r="4"/>
            <path d="M23 21v-2a4 4 0 0 0-3-3.87"/>
            <path d="M16 3.13a4 4 0 0 1 0 7.75"/>
          </svg>
          <span>Clientes</span>
        </RouterLink>

        <div class="nav-separator">ARQUIVO</div>

        <a class="nav-item disabled">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <path d="M3 9l9-7 9 7v11a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2z"/>
          </svg>
          <span>Dashboard</span>
          <span class="nav-badge">Em breve</span>
        </a>

        <a class="nav-item disabled">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <rect x="3" y="4" width="18" height="18" rx="2" ry="2"/>
            <line x1="16" y1="2" x2="16" y2="6"/>
            <line x1="8" y1="2" x2="8" y2="6"/>
            <line x1="3" y1="10" x2="21" y2="10"/>
          </svg>
          <span>Treinamentos</span>
          <span class="nav-badge">Em breve</span>
        </a>

        <a class="nav-item disabled">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <path d="M20 21v-2a4 4 0 0 0-4-4H8a4 4 0 0 0-4 4v2"/>
            <circle cx="12" cy="7" r="4"/>
          </svg>
          <span>Técnico</span>
          <span class="nav-badge">Em breve</span>
        </a>

        <a class="nav-item disabled">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <line x1="8" y1="6" x2="21" y2="6"/>
            <line x1="8" y1="12" x2="21" y2="12"/>
            <line x1="8" y1="18" x2="21" y2="18"/>
            <line x1="3" y1="6" x2="3.01" y2="6"/>
            <line x1="3" y1="12" x2="3.01" y2="12"/>
            <line x1="3" y1="18" x2="3.01" y2="18"/>
          </svg>
          <span>Vendedores</span>
          <span class="nav-badge">Em breve</span>
        </a>

        <a class="nav-item disabled">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <path d="M14.7 6.3a1 1 0 0 0 0 1.4l1.6 1.6a1 1 0 0 0 1.4 0l3.77-3.77a6 6 0 0 1-7.94 7.94l-6.91 6.91a2.12 2.12 0 0 1-3-3l6.91-6.91a6 6 0 0 1 7.94-7.94l-3.76 3.76z"/>
          </svg>
          <span>Serviços</span>
          <span class="nav-badge">Em breve</span>
        </a>
      </nav>

      <!-- Rodapé sidebar -->
      <div class="sidebar-footer">
        <a class="nav-item disabled">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <rect x="3" y="4" width="18" height="18" rx="2" ry="2"/>
            <line x1="16" y1="2" x2="16" y2="6"/>
            <line x1="8" y1="2" x2="8" y2="6"/>
            <line x1="3" y1="10" x2="21" y2="10"/>
          </svg>
          <span>Agenda</span>
          <span class="nav-badge">Em breve</span>
        </a>
        <a class="nav-item disabled">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <circle cx="12" cy="12" r="3"/>
            <path d="M19.07 4.93a10 10 0 0 1 0 14.14M4.93 4.93a10 10 0 0 0 0 14.14"/>
          </svg>
          <span>Configurações</span>
          <span class="nav-badge">Em breve</span>
        </a>
      </div>
    </aside>

    <!-- Conteúdo principal -->
    <main class="main-content">
      <RouterView />
    </main>

  </div>
</template>

<script setup>
</script>

<style>
.layout {
  display: flex;
  min-height: 100vh;
}

/* ---- SIDEBAR ---- */
.sidebar {
  width: 220px;
  min-width: 220px;
  background: var(--sidebar-bg);
  display: flex;
  flex-direction: column;
  position: fixed;
  top: 0;
  left: 0;
  height: 100vh;
  z-index: 100;
  overflow-y: auto;
}

.sidebar-header {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 20px 16px 16px;
  border-bottom: 1px solid rgba(255,255,255,0.07);
}

.sidebar-avatar {
  width: 38px;
  height: 38px;
  min-width: 38px;
  background: var(--primary);
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
}

.sidebar-avatar svg {
  width: 20px;
  height: 20px;
}

.sidebar-user {
  display: flex;
  flex-direction: column;
  overflow: hidden;
}

.sidebar-username {
  color: #fff;
  font-weight: 600;
  font-size: 13.5px;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.sidebar-email {
  color: var(--sidebar-text);
  font-size: 11px;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.sidebar-nav {
  flex: 1;
  padding: 12px 8px;
  display: flex;
  flex-direction: column;
  gap: 2px;
}

.nav-separator {
  font-size: 10px;
  font-weight: 700;
  letter-spacing: 0.08em;
  color: var(--sidebar-text);
  padding: 10px 8px 4px;
  opacity: 0.6;
}

.nav-item {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 8px 10px;
  border-radius: 7px;
  color: var(--sidebar-text);
  text-decoration: none;
  font-size: 13.5px;
  font-weight: 500;
  cursor: pointer;
  transition: background 0.15s, color 0.15s;
  position: relative;
}

.nav-item svg {
  width: 17px;
  height: 17px;
  min-width: 17px;
}

.nav-item:hover:not(.disabled) {
  background: var(--sidebar-hover);
  color: #fff;
}

.nav-item.router-link-active {
  background: var(--sidebar-active);
  color: #fff;
}

.nav-item.disabled {
  opacity: 0.45;
  cursor: not-allowed;
  pointer-events: none;
}

.nav-badge {
  margin-left: auto;
  font-size: 10px;
  background: rgba(255,255,255,0.1);
  color: var(--sidebar-text);
  padding: 2px 6px;
  border-radius: 10px;
  font-weight: 500;
}

.sidebar-footer {
  padding: 8px 8px 16px;
  border-top: 1px solid rgba(255,255,255,0.07);
  display: flex;
  flex-direction: column;
  gap: 2px;
}

/* ---- CONTEÚDO ---- */
.main-content {
  margin-left: 220px;
  flex: 1;
  min-height: 100vh;
}
</style>