// Asegúrate de usar el selector correcto (# para ID)
const permisosCheck = document.querySelectorAll(".permisos-check");
const permisoInput = document.querySelector("#permisos"); // Cambiado a ID

let permisos = [];

permisosCheck.forEach(check => {
  check.addEventListener("change", (ev) => {
    const valor = ev.target.value;


    if (ev.target.checked) {
      // Si se marca, lo agregamos
      if (!permisos.includes(valor)) {
        permisos.push(valor);
      }
    } else {
      // Si se desmarca, lo quitamos
      permisos = permisos.filter(p => p !== valor);
    }

    // Actualizamos el input hidden
    if (permisoInput) {
      permisoInput.value = permisos.join(",");
    }
  });
});
