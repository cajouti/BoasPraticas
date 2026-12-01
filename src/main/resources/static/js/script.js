// 1. Toggle da Sidebar
const toggleBtn = document.getElementById('toggleSidebar');
const sidebar = document.getElementById('sidebar');

if (toggleBtn && sidebar) {
    toggleBtn.addEventListener('click', () => {
        sidebar.classList.toggle('hidden');
    });
}

// 2. Tema Claro / Escuro (Redução de Luz Azul) com memória entre telas
const btnTema = document.getElementById('btnTema');
const temaSalvo = localStorage.getItem('tema');

if (temaSalvo === 'dark') {
    document.body.classList.add('dark-mode');
    if (btnTema) btnTema.textContent = '☀️ Modo Claro';
}

if (btnTema) {
    btnTema.addEventListener('click', () => {
        document.body.classList.toggle('dark-mode');
        const isDark = document.body.classList.contains('dark-mode');
        localStorage.setItem('tema', isDark ? 'dark' : 'light');
        btnTema.textContent = isDark ? '☀️ Modo Claro' : '🌙 Modo Escuro';
    });
}

// 3. Botão Voltar ao Topo
const btnTopo = document.getElementById('btnTopo');

if (btnTopo) {
    window.addEventListener('scroll', () => {
        if (window.scrollY > 150) {
            btnTopo.classList.add('show');
        } else {
            btnTopo.classList.remove('show');
        }
    });

    btnTopo.addEventListener('click', () => {
        window.scrollTo({ top: 0, behavior: 'smooth' });
    });
}

// 4. Transição Suave ao Sair da Tela
document.querySelectorAll('a[href]').forEach(link => {
    const href = link.getAttribute('href');
    if (href && !href.startsWith('#')) {
        link.addEventListener('click', function(e) {
            e.preventDefault();
            document.body.classList.add('page-exit');
            setTimeout(() => {
                window.location.href = href;
            }, 220);
        });
    }
});

// 5. Dicas de Clean Code na Tela 1 (5 Dicas)
const btnDica = document.getElementById('btnDica');
const textoDica = document.getElementById('textoDica');

if (btnDica) {
    const dicas = [
        "Dica 1: Dê nomes claros para variáveis e métodos (ex: calcularSalarioLiquido em vez de calc).",
        "Dica 2: Cada método deve ter apenas uma única responsabilidade.",
        "Dica 3: Evite comentários óbvios; deixe o próprio código explicar o que faz.",
        "Dica 4 (DRY - Don't Repeat Yourself): Não duplique blocos de código; crie métodos ou classes reutilizáveis.",
        "Dica 5 (KISS - Keep It Simple): Prefira soluções simples e diretas em vez de lógicas complexas sem necessidade."
    ];
    let indiceDica = 0;

    btnDica.addEventListener('click', () => {
        textoDica.textContent = dicas[indiceDica];
        indiceDica = (indiceDica + 1) % dicas.length;
    });
}

// 6. Botão de Agradecimento na Tela 3
const btnAplauso = document.getElementById('btnAplauso');
const msgAplauso = document.getElementById('msgAplauso');

if (btnAplauso) {
    btnAplauso.addEventListener('click', () => {
        msgAplauso.textContent = "❤️ Obrigado a todos os professores por inspirarem a próxima geração de desenvolvedores!";
    });
}

// 7. Lógica do Carrossel (Tela 1)
let slideAtual = 0;
const slides = document.querySelectorAll('.slide');

function mostrarSlide(index) {
    if (slides.length === 0) return;
    slides.forEach(s => s.classList.remove('active'));
    slideAtual = (index + slides.length) % slides.length;
    slides[slideAtual].classList.add('active');
}

function mudarSlide(direcao) {
    mostrarSlide(slideAtual + direcao);
}

mostrarSlide(0);
