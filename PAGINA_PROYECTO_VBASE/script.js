const slides = document.querySelectorAll('input[name="slide"]');
const carousel = document.querySelector('.carousel');

let currentSlide = 0;
let autoplay;

function showNextSlide() {
    if (!slides.length) return;
    currentSlide = (currentSlide + 1) % slides.length;
    slides[currentSlide].checked = true;
}

function startAutoplay() {
    if (!carousel || !slides.length) return;
    clearInterval(autoplay);
    autoplay = setInterval(showNextSlide, 5000);
}

if (carousel && slides.length) {
    slides.forEach((slide, index) => {
        slide.addEventListener('change', () => {
            currentSlide = index;
            startAutoplay();
        });
    });

    carousel.addEventListener('mouseenter', () => clearInterval(autoplay));
    carousel.addEventListener('mouseleave', startAutoplay);
    startAutoplay();
}

const contactForm = document.querySelector('#contact-form');

if (contactForm) {
    contactForm.addEventListener('submit', (event) => {
        event.preventDefault();

        const formData = new FormData(contactForm);
        const name = formData.get('name');
        const email = formData.get('email');
        const subject = formData.get('subject');
        const message = formData.get('message');
        const status = document.querySelector('#form-status');

        const mailSubject = encodeURIComponent(`Consulta Box Express: ${subject}`);
        const mailBody = encodeURIComponent(`Nombre: ${name}\nCorreo: ${email}\n\n${message}`);

        if (status) {
            status.textContent = 'Abriendo tu aplicación de correo...';
        }

        window.location.href = `mailto:boxexpress@gmail.com?subject=${mailSubject}&body=${mailBody}`;
    });
}
