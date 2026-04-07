(function () {
    const body = document.body;
    const active = body.dataset.nav || "";

    const navItems = [
        { key: "introduction", label: "Introduction", href: "/introduction.html" },
        { key: "knowledge", label: "Knowledge", href: "/index.html#knowledge-core" },
        { key: "temples", label: "Temples and Palaces", href: "/index.html#temples" },
        { key: "culture", label: "Culture & Arts", href: "/index.html#culture-arts" },
        { key: "community", label: "Community", href: "/index.html#community" },
        { key: "library", label: "Library", href: "/library.html" }
    ];

    const navHtml = navItems.map((item) => {
        const activeClass = item.key === active ? " class=\"is-active\"" : "";
        return `<a${activeClass} href="${item.href}">${item.label}</a>`;
    }).join("");

    const header = `
        <header class="intro-header" id="topbar">
            <div class="intro-header__inner">
                <a class="intro-brand" href="/index.html" aria-label="Sac Xuan Cua Mau">
                    <span class="intro-brand__cap">S</span><span class="intro-brand__rest">ac Xuan Cua Mau</span>
                </a>
                <nav class="intro-nav" aria-label="Primary">${navHtml}</nav>
                <button class="intro-search" type="button" aria-label="Search">
                    <img src="/media/intro/header-search.svg" alt="" aria-hidden="true" />
                </button>
            </div>
        </header>
    `;

    const footer = `
        <footer class="intro-footer">
            <div class="intro-footer__texture" aria-hidden="true">
                <img src="/media/intro/figma-image30.png" alt="" />
            </div>
            <div class="intro-footer__grid">
                <div class="intro-footer__brand">
                    <h2>The Radiance of Spring at the Mother's Gate</h2>
                    <p>Exploring and preserving Vietnam's spiritual heritage through a modern and scholarly lens.</p>
                </div>
                <div class="intro-footer__column">
                    <h3>Explore</h3>
                    <a href="/introduction.html">Introduction</a>
                    <a href="/index.html#knowledge-core">Knowledge</a>
                    <a href="/index.html#temples">Temples and Palaces</a>
                    <a href="/index.html#culture-arts">Culture &amp; Arts</a>
                    <a href="/index.html#community">Community</a>
                    <a href="/library.html">Library</a>
                </div>
                <div class="intro-footer__column">
                    <h3>Connect</h3>
                    <a href="https://www.facebook.com/" target="_blank" rel="noreferrer">Facebook</a>
                    <a href="https://www.instagram.com/" target="_blank" rel="noreferrer">Instagram</a>
                    <a href="https://www.youtube.com/" target="_blank" rel="noreferrer">YouTube</a>
                </div>
            </div>
            <div class="intro-footer__legal" id="library">
                <img class="intro-footer__divider" src="/media/intro/footer-divider.svg" alt="" aria-hidden="true" />
                <p>&copy; 2026 Sac Xuan Cua Mau. All rights reserved.</p>
                <div class="intro-footer__links">
                    <a href="/library.html">Privacy Policy</a>
                    <a href="/library.html">Terms of Service</a>
                </div>
            </div>
        </footer>
    `;

    const headerSlot = document.querySelector("[data-site-header]");
    const footerSlot = document.querySelector("[data-site-footer]");

    if (headerSlot) {
        headerSlot.innerHTML = header;
        headerSlot.classList.add("site-header-slot");
    }

    if (footerSlot) {
        footerSlot.innerHTML = footer;
        footerSlot.classList.add("site-footer-slot");
    }
})();
