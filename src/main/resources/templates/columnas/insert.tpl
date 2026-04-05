 layout 'layout.tpl',
        pageTitle: 'Insertar Columna',
        contentBody: {
        h1('Agregar Columna')
        form(action: '/columnas/add', method: 'POST') {
            p {
                label(for: 'nombre', 'Nombre : ')
                input(type: 'text', name: 'nombre', id: 'nombre')
            }
            p {
                label(for: 'tipo-lista', 'Tipos : ')
                select(class: "form-select", id: "tipos-select"){
                  for(tipo in tipos){
                    <option value="${tipo}">yield "${tipo}"</option>
                  }
                }
                input(type: 'hidden', name: 'tipo', id: 'tipo')
            }
            p {
                // 1. Label simple sin envolver todo el bloque
                label(for: 'permisos-lista', 'Permisos:')
                
                ul(class: "list-group", id: "permisos-lista") {
                    for(permiso in permisos) {
                        li(class: "list-group-item") {
                            div(class: 'form-check') {
                                // Nota: el ID del checkbox debe ser único
                                input(class: "form-check-input permisos-check", type: 'checkbox', value: permiso, id: "check-${permiso}")
                                label(class: "form-check-label", for: "check-${permiso}", permiso)
                            }
                        }
                    }
                }
                
                // 2. El input hidden FUERA de la estructura de la lista
                input(type: 'hidden', name: 'permisos', id: 'permisos', value: '')
            }
            p {
                label(for: 'fechaCreacion', 'FechaCreacion : ')
                input(type: 'datetime-local', name: 'fechaCreacion', id: 'fechaCreacion')
            }
            p {
              if(metadatosId != null){
                input(type: 'hidden', name: 'idMetadata', id: 'idMetadata', value: "${metadatosId}")
              }
            }
            button(type: 'submit', 'Guardar')
            a(href: '/columnas', 'Cancelar')
            yieldUnescaped('<script src="/js/columnas/insert.js"></script>')
            yieldUnescaped('<script src="/js/usuarios/insert.js"></script>')
    }
}
