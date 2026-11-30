/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/ClientSide/javascript.js to edit this template
 */

(() => {
  'use strict';

  const getStoredTheme = () => localStorage.getItem('theme');
  const setStoredTheme = theme => localStorage.setItem('theme', theme);

  const getPreferredTheme = () => {
    const storedTheme = getStoredTheme();
    if (storedTheme) {
      return storedTheme;
    }
    return 'auto';
  };

  const setTheme = theme => {
    const activeTheme = theme === 'auto' 
      ? (window.matchMedia('(prefers-color-scheme: dark)').matches ? 'dark' : 'light')
      : theme;
    
    document.documentElement.setAttribute('data-bs-theme', activeTheme);
  };

  // Executa imediatamente para aplicar o tema antes da renderização da tela
  setTheme(getPreferredTheme());

  const updateThemeUI = () => {
    const theme = getPreferredTheme();
    const activeTheme = document.documentElement.getAttribute('data-bs-theme');
    const themeIconActive = document.querySelector('#themeIconActive');

    if (themeIconActive) {
      if (activeTheme === 'dark') {
        themeIconActive.className = 'bi bi-moon-stars-fill text-info my-1';
      } else {
        themeIconActive.className = 'bi bi-sun-fill text-warning my-1';
      }
    }

    document.querySelectorAll('[data-bs-theme-value]').forEach(btn => {
      const val = btn.getAttribute('data-bs-theme-value');
      if (val === theme) {
        btn.classList.add('active');
      } else {
        btn.classList.remove('active');
      }
    });
  };

  // Escuta cliques dinamicamente (imune a substituições de DOM via AJAX JSF)
  document.addEventListener('click', (event) => {
    const toggle = event.target.closest('[data-bs-theme-value]');
    if (toggle) {
      const theme = toggle.getAttribute('data-bs-theme-value');
      setStoredTheme(theme);
      setTheme(theme);
      updateThemeUI();
    }
  });

  // Inicializa eventos após o carregamento do DOM
  document.addEventListener('DOMContentLoaded', () => {
    updateThemeUI();

    // Lógica do Modal de Confirmação
    const exampleModal = document.getElementById('modalConfirmacao');
    if (exampleModal) {
      let botaoOrigem = null;

      exampleModal.addEventListener('show.bs.modal', event => {
        botaoOrigem = event.relatedTarget ? event.relatedTarget.closest('button') : null;
        if (botaoOrigem) {
          const mensagem = botaoOrigem.getAttribute('data-bs-mensagem');
          const modalMensagem = exampleModal.querySelector('#modalMensagem');
          if (modalMensagem && mensagem) {
            modalMensagem.textContent = mensagem;
          }
        }
      });

      const btnModalConfirmar = document.getElementById('btnModalConfirmar');
      if (btnModalConfirmar) {
        btnModalConfirmar.addEventListener('click', () => {
          if (botaoOrigem) {
            const bsModal = bootstrap.Modal.getInstance(exampleModal);
            if (bsModal) {
              bsModal.hide();
            }
            botaoOrigem.removeAttribute('type');
            botaoOrigem.removeAttribute('data-bs-toggle');
            botaoOrigem.click();
            botaoOrigem.setAttribute('data-bs-toggle', 'modal');
          }
        });
      }
    }
  });

  // Reavalia a UI do tema em caso de requisições AJAX do JSF
  if (typeof jsf !== 'undefined') {
    jsf.ajax.addOnEvent((data) => {
      if (data.status === 'success') {
        updateThemeUI();
      }
    });
  }
})();