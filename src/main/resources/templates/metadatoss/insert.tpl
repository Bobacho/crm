 layout 'layout.tpl',
        pageTitle: 'Insertar Metadatos',
        contentBody: {
        h1('Agregar Metadatos')
        form(action: '/metadatoss/add', method: 'POST') {
            p {
                label(for: 'nombre', 'Nombre : ')
                input(type: 'text', name: 'nombre', id: 'nombre')
            }
            p {
                label(for: 'catalogo', 'Catalogo : ')
                input(type: 'text', name: 'catalogo', id: 'catalogo')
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
              if(organizacionId != null){
                input(type: 'hidden', name: 'organizacionId', id: 'organizacionId', value: "${organizacionId}")
              }
            }
            button(type: 'submit', 'Guardar')
            a(href: '/metadatoss', 'Cancelar')
        yieldUnescaped('<script src="/js/usuarios/insert.js"></script>')
    }
}
