const columnas = document.querySelectorAll(".columna")
const valor = {}

const valorInput = document.querySelector("#valor")

columnas.forEach((columna) => {
	columna.addEventListener("change", (ev) => {
		const v = ev.target.value
		valor[columna.id] = v
		valorInput.value = JSON.stringify(valor)
	})
})
