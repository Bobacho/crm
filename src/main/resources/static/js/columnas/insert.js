const tipoSelect = document.querySelector("#tipos-select")
const tipoInput = document.querySelector("#tipo")

tipoSelect.addEventListener("change", (ev) => {
  tipoInput.value = tipoSelect.value
})
