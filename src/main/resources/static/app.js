const topbar = document.getElementById("topbar");

window.addEventListener("scroll", () => {
    if (!topbar) {
        return;
    }

    if (window.scrollY > 24) {
        topbar.style.boxShadow = "0 10px 28px rgba(0,0,0,.18)";
    } else {
        topbar.style.boxShadow = "none";
    }
});

const revealObserver = new IntersectionObserver((entries) => {
    entries.forEach((entry) => {
        if (entry.isIntersecting) {
            entry.target.classList.add("show");
            revealObserver.unobserve(entry.target);
        }
    });
}, { threshold: 0.15 });

document.querySelectorAll(".reveal").forEach((element) => revealObserver.observe(element));
