// dashboard.js - loads the module HTML into the frame area
document.addEventListener("DOMContentLoaded", () => {
  const frame = document.getElementById("content-frame");
  document.querySelectorAll(".big-btn").forEach(btn => {
    btn.addEventListener("click", async () => {
      const page = btn.getAttribute("data-page");
      try {
        const res = await fetch(`/${page}`);
        if (!res.ok) {
          frame.innerHTML = `<p class="hint">Failed to load page ${page}</p>`;
          return;
        }
        const html = await res.text();
        frame.innerHTML = html;
        // dynamically execute module JS if present
        const scriptName = page.replace('.html','.js');
        loadModuleScript(`/js/${scriptName}`);
      } catch (err) {
        frame.innerHTML = `<p class="hint">Error loading ${page}: ${err}</p>`;
      }
    });
  });
});

// helper to load module script only once
function loadModuleScript(src) {
  // remove previous module script if exists
  const existing = document.querySelector('#module-script');
  if (existing) existing.remove();
  const s = document.createElement('script');
  s.id = 'module-script';
  s.src = src;
  s.defer = true;
  s.onerror = () => console.warn('Module script not found:', src);
  document.body.appendChild(s);
}
