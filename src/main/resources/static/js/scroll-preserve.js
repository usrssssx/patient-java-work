(() => {
    const STORAGE_KEY = 'patients-app-scroll-position';

    if ('scrollRestoration' in window.history) {
        window.history.scrollRestoration = 'manual';
    }

    const restoreScroll = () => {
        const stored = sessionStorage.getItem(STORAGE_KEY);
        if (!stored) {
            return;
        }
        const value = parseInt(stored, 10);
        sessionStorage.removeItem(STORAGE_KEY);
        if (!Number.isNaN(value)) {
            window.scrollTo(0, value);
        }
    };

    window.addEventListener('DOMContentLoaded', () => {
        restoreScroll();
        const forms = document.querySelectorAll('form[data-scroll-preserve]');
        forms.forEach((form) => {
            form.addEventListener('submit', () => {
                sessionStorage.setItem(STORAGE_KEY, String(window.scrollY || window.pageYOffset));
            }, { capture: true });
        });
    });

    window.addEventListener('pageshow', (event) => {
        if (event.persisted) {
            restoreScroll();
        }
    });
})();
