// Menú hamburguesa accesible
const menuToggle = document.querySelector('.menu-toggle');
const navMenu = document.querySelector('.nav-menu');

menuToggle.addEventListener('click', () => {
    navMenu.classList.toggle('active');
    const isExpanded = navMenu.classList.contains('active');
    menuToggle.setAttribute('aria-expanded', isExpanded);
});

// Despliegue dinámico de listas en tarjetas
const expandButtons = document.querySelectorAll('.expand-btn');

expandButtons.forEach(button => {
    button.addEventListener('click', () => {
        const card = button.closest('.sim-card');
        const list = card.querySelector('.dynamic-list');
        const isExpanded = button.getAttribute('aria-expanded') === 'true';

        if (isExpanded) {
            list.style.display = 'none';
            button.textContent = 'Ver Más';
            button.setAttribute('aria-expanded', 'false');
        } else {
            list.style.display = 'block';
            button.textContent = 'Ocultar';
            button.setAttribute('aria-expanded', 'true');
        }
    });
});